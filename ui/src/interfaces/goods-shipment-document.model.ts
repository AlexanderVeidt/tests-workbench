import { GoodsShipmentItem } from './goods-shipment-item.model';
import {BaseDto} from "./base-dto";

export interface GoodsShipmentDocument extends BaseDto {

    documentDate: string;
    documentNumber: string;
    contractorId: number;
    contractId: number;
    warehouseId: number;
    posted: boolean;
    items: GoodsShipmentItem[];
}
