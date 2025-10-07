import {BaseDto} from "./base-dto";

export interface GoodsShipmentItem extends BaseDto {

    productId: number;
    quantity: string;
    price: string;
    amount: string;
}
