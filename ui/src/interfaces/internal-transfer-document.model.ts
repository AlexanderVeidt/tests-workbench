import {InternalTransferItemDto} from "./internal-transfer-item.model";
import {BaseDto} from "./base-dto";

export interface InternalTransferDocumentDto extends BaseDto {

    documentDate: string; // ISO-строка
    documentNumber: string;
    sourceWarehouseId: number;
    targetWarehouseId: number;
    posted: boolean;
    items: InternalTransferItemDto[];
}
