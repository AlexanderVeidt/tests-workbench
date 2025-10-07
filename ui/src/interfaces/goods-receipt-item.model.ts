import {BaseDto} from "./base-dto";

export interface GoodsReceiptItem extends BaseDto {

    productId: number;
    name: string;
    quantity: number;
    price: number;
    amount: number;
}
