import {useEffect,useState} from 'react';
import {client,read,displayAmount,type Dashboard} from '../api';
// DES-02/03, BR-02/04/05. Server-side permission projection is authoritative.
export function DashboardAccounts(){
 const [data,setData]=useState<Dashboard|null>(null); const [error,setError]=useState(''); const [loading,setLoading]=useState(true); const [refresh,setRefresh]=useState(0);
 useEffect(()=>{const abort=new AbortController();setLoading(true);setData(null);setError('');read<Dashboard>(`/v2/clients/${client}/dashboard/accounts`,abort.signal).then(d=>{if(!abort.signal.aborted)setData(d)}).catch(e=>{if(!abort.signal.aborted)setError(e.message)}).finally(()=>{if(!abort.signal.aborted)setLoading(false)});return()=>abort.abort()},[refresh]);
 return <section><div className="section-head"><div><h2>Accounts and balances</h2><p>Authorised accounts · available balances only</p></div><button disabled={loading} onClick={()=>setRefresh(v=>v+1)}>Refresh</button></div>
 <div aria-live="polite">{loading&&<p>Loading accounts…</p>}{error&&<p role="alert">{error}</p>}{data?.accounts.length===0&&<p>No accounts available</p>}</div>
 {data&&data.accounts.length>0&&<table><thead><tr><th>Account</th><th>Currency</th><th>Available balance</th><th>Status</th></tr></thead><tbody>{data.accounts.map(a=><tr key={a.maskedId}><td>{a.maskedId}<small>{a.type}</small></td><td>{a.currency}</td><td>{a.status==='RESTRICTED'||a.status==='UNAVAILABLE'?'—':displayAmount(a.availableBalance,a.currency)}{a.asOfUtc&&a.status!=='RESTRICTED'&&a.status!=='UNAVAILABLE'&&<small>{a.asOfUtc}</small>}</td><td><span className={'status '+a.status.toLowerCase()}>{a.status[0]+a.status.slice(1).toLowerCase()}</span></td></tr>)}</tbody></table>}
 {data&&<small>Reference: {data.correlationId}</small>}</section>
}
