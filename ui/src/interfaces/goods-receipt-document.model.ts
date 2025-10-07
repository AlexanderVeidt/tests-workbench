import { GoodsReceiptItem } from './goods-receipt-item.model';
import {BaseDto} from "./base-dto";

export interface GoodsReceiptDocument extends BaseDto {

    documentDate: string; // ISO format: 'YYYY-MM-DD'
    documentNumber: string;

    contractorId: number;
    contractorName: string;

    contractId: number;
    contractName: string;

    warehouseId: number;
    warehouseName: string;

    items: GoodsReceiptItem[];

    comment: string;
    posted: boolean;

    createdAt?: string;
    updatedAt?: string;
}
