import {BaseDto} from "./base-dto";

export interface AssemblyComponentItemDto extends BaseDto {

    productId: number;
    quantity: number;
}

export interface AssemblyResultItemDto extends BaseDto {

    productId: number;
    quantity: number;
}

export interface AssemblyDocumentDto extends BaseDto {

    documentDate: string; // ISO format: '2025-10-06'
    documentNumber: string;
    warehouseId: number;
    posted: boolean;
    components: AssemblyComponentItemDto[];
    results: AssemblyResultItemDto[];
}
