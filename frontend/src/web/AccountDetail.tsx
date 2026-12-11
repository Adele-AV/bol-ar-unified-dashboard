import {useEffect,useState} from 'react';
import {read,client,displayAmount,type Account,type Detail} from '../api';
export function AccountDetail({account,onBack}:{account:Account;onBack:()=>void}){
 const [data,setData]=useState<Detail|null>(null);const [error,setError]=useState('');
 useEffect(()=>{const c=new AbortController();read<Detail>(`/v1/clients/${client}/accounts/${encodeURIComponent(account.accountId)}/balance`,c.signal).then(x=>{if(!c.signal.aborted)setData(x)}).catch(e=>{if(!c.signal.aborted)setError(e.message)});return()=>c.abort()},[account.accountId]);
 return <section><button onClick={onBack}>Back to accounts</button><h2>{account.maskedId}</h2>{error?<p role="alert">{error}</p>:data?<><p>Available: {displayAmount(data.availableBalance,data.currency)}</p><p>Ledger: {displayAmount(data.ledgerBalance,data.currency)}</p><small>{data.asOfUtc}</small></>:<p>Loading balance…</p>}</section>
}
