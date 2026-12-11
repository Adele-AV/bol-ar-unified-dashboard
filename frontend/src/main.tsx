import {createRoot} from 'react-dom/client';
import {useState} from 'react';
import {DashboardAccounts} from './web/DashboardAccounts';
import {AccountsList} from './web/AccountsList';
import './styles.css';
function App(){const [page,setPage]=useState<'target'|'existing'>('target');return <main><header><p className="eyebrow">Independent fictional reference application</p><h1>Unified banking dashboard</h1><p>Client DEMO-C01 · Synthetic fixture · Fixed reference clock</p></header><nav aria-label="View"><button aria-pressed={page==='target'} onClick={()=>setPage('target')}>Unified dashboard</button><button aria-pressed={page==='existing'} onClick={()=>setPage('existing')}>Existing journey</button></nav>{page==='target'?<DashboardAccounts/>:<AccountsList/>}<footer>Local development only. No connection to a financial institution.</footer></main>};
createRoot(document.getElementById('root')!).render(<App/>);
