import {describe,it,expect} from 'vitest';import {displayAmount} from './api';
describe('BR-03 decimal display',()=>{it('preserves currency and decimals',()=>expect(displayAmount('12500.00','ZAR')).toBe('ZAR 12,500.00'));it('distinguishes zero and null',()=>{expect(displayAmount('0.00','USD')).toBe('USD 0.00');expect(displayAmount(null,'USD')).toBe('—')})});
