-- Optional PostgreSQL logical model; not wired into the running fixture app.
CREATE TABLE client (client_id text PRIMARY KEY);
CREATE TABLE account (account_id text PRIMARY KEY, client_id text NOT NULL REFERENCES client, masked_id text NOT NULL, account_type text NOT NULL, currency char(3) NOT NULL, UNIQUE(client_id,account_id));
CREATE TABLE client_relationship (user_id text, client_id text REFERENCES client, PRIMARY KEY(user_id,client_id));
CREATE TABLE account_grant (user_id text, client_id text, account_id text, permission text CHECK(permission IN ('VIEW_ACCOUNT','VIEW_BALANCE')), PRIMARY KEY(user_id,client_id,account_id,permission), FOREIGN KEY(user_id,client_id) REFERENCES client_relationship, FOREIGN KEY(client_id,account_id) REFERENCES account(client_id,account_id));
CREATE TABLE balance_snapshot (account_id text PRIMARY KEY REFERENCES account, available numeric(20,2) NOT NULL, ledger numeric(20,2) NOT NULL, as_of_utc timestamptz NOT NULL);
