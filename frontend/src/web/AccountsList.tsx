import {useEffect,useState} from 'react';
import {read,client,type Account} from '../api';
import {AccountDetail} from './AccountDetail';
// ASIS-01: list does not show balances; navigate to separate detail.
export function AccountsList(){
 const [accounts,setAccounts]=useState<Account[]|null>(null);const [selected,setSelected]=useState<Account|null>(null);const [error,setError]=useState('');const [retry,setRetry]=useState(0);
 useEffect(()=>{const c=new AbortController();setAccounts(null);setError('');read<Account[]>(`/v1/clients/${client}/accounts`,c.signal).then(x=>{if(!c.signal.aborted)setAccounts(x)}).catch(e=>{if(!c.signal.aborted)setError(e.message)});return()=>c.abort()},[retry]);
 if(selected)return <AccountDetail account={selected} onBack={()=>{setSelected(null);setRetry(n=>n+1)}}/>;
 return <section><h2>Existing account list</h2><p>Open an account to view its balance.</p>{error?<><p role="alert">{error}</p><button onClick={()=>setRetry(n=>n+1)}>Retry</button></>:accounts===null?<p>Loading…</p>:accounts.length===0?<p>No accounts available</p>:<ul>{accounts.map(a=><li key={a.accountId}><button onClick={()=>setSelected(a)}>{a.maskedId} · {a.type} · {a.currency}</button></li>)}</ul>}</section>
}
