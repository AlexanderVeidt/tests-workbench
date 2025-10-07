import { BaseDto } from './base-dto';

export interface DisassemblyResultItemDto extends BaseDto {

    productId: number;
    quantity: number;
}

export interface DisassemblyDocumentDto extends BaseDto {

    documentDate: string; // ISO: '2025-10-06'
    documentNumber: string;
    warehouseId: number;
    sourceProductId: number;
    sourceQuantity: number;
    posted: boolean;
    results: DisassemblyResultItemDto[];
}
