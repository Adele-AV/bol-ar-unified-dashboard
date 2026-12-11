export type Status='FRESH'|'STALE'|'RESTRICTED'|'UNAVAILABLE';
export type Row={maskedId:string;type:string;currency:string;availableBalance:string|null;asOfUtc:string|null;status:Status};
export type Account={accountId:string;maskedId:string;type:string;currency:string};
export type Detail={availableBalance:string;ledgerBalance:string;currency:string;asOfUtc:string};
export type Dashboard={accounts:Row[];correlationId:string};
export async function read<T>(path:string,signal?:AbortSignal):Promise<T>{
 const res=await fetch(path,{headers:{'X-Demo-User':'DEMO-U01'},cache:'no-store',signal});
 if(!res.ok)throw new Error(res.status===403?'Access denied':res.status===401?'Sign-in required':'Service unavailable. Please retry.');
 return res.json() as Promise<T>;
}
export const client='DEMO-C01';
export function displayAmount(value:string|null,currency:string){return value===null?'—':`${currency} ${value.replace(/\B(?=(\d{3})+(?!\d))/g,',')}`;}
