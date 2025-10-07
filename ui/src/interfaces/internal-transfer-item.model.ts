import {BaseDto} from "./base-dto";

export interface InternalTransferItemDto extends BaseDto {

    productId: number;
    quantity: number;
}
