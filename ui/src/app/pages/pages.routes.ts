import { Routes } from '@angular/router';
import { Empty } from './empty/empty';
import { Warehouses } from './warehouses/warehouses';
import { ItemTypesComponent } from './item-types/item-types.component';
import { ContractorsComponent } from './contractors/contractors.component';
import { ContractsComponent } from './contracts/contracts.component';

import { GoodsShipmentDocumentFormComponent } from './goods-shipment/form/goods-shipment-document-form.component';
import { GoodsShipmentDocumentCatalogComponent } from './goods-shipment/catalog/goods-shipment-document-catalog.component';

import { GoodsReceiptDocumentComponent } from './goods-receipt/catalog/goods-receipt-document.component';
import { GoodsReceiptItemListComponent } from './goods-receipt/catalog/goods-receipt-item-list.component';
import { GoodsReceiptDocumentFormComponent } from './goods-receipt/form/goods-receipt-document-form.component';

import { InternalTransferDocumentComponent } from './internal-transfer/internal-transfer-document.component';
import { InternalTransferDocumentFormComponent } from './internal-transfer/form/internal-transfer-document-form.component';
import { InternalTransferItemListComponent } from './internal-transfer/catalog/internal-transfer-item-list.component';

import { AssemblyDocumentListComponent } from './assembly/catalog/assembly-document-list.component';
import { AssemblyDocumentFormComponent } from './assembly/form/assembly-document-form.component';

import { DisassemblyDocumentListComponent } from './disassembly/catalog/disassembly-document-list.component';
import { DisassemblyDocumentFormComponent } from './disassembly/from/disassembly-document-form.component';


export default [
    { path: 'empty', component: Empty },
    { path: 'warehouses', component: Warehouses },
    { path: 'item-types', component: ItemTypesComponent },
    { path: 'contractors', component: ContractorsComponent },
    { path: 'contracts', component: ContractsComponent },

    // 🚚 Отгрузка ТМЦ
    { path: 'goods-shipment/from', component: GoodsShipmentDocumentFormComponent },
    { path: 'goods-shipment/from/:id', component: GoodsShipmentDocumentFormComponent },
    { path: 'goods-shipment/catalog', component: GoodsShipmentDocumentCatalogComponent },
    { path: 'goods-shipment', component: GoodsShipmentDocumentCatalogComponent },
    { path: 'goods-shipment/create', component: GoodsShipmentDocumentFormComponent },

    // 📥 Приход ТМЦ
    { path: 'goods-receipt', component: GoodsReceiptDocumentComponent },
    { path: 'goods-receipt/from', component: GoodsReceiptDocumentFormComponent },
    { path: 'goods-receipt/from/:id', component: GoodsReceiptDocumentFormComponent },
    { path: 'goods-receipt/catalog', component: GoodsReceiptItemListComponent },
    { path: 'goods-receipt/create', component: GoodsReceiptDocumentFormComponent },

    // Внутреннее перемещение
    { path: 'internal-transfer', component: InternalTransferDocumentComponent },
    { path: 'internal-transfer/from', component: InternalTransferDocumentFormComponent },
    { path: 'internal-transfer/from/:id', component: InternalTransferDocumentFormComponent },
    { path: 'internal-transfer/catalog', component: InternalTransferItemListComponent },

    // Комплектация
    { path: 'assembly',  component: AssemblyDocumentListComponent },
    { path: 'assembly/:id', component: AssemblyDocumentFormComponent },

    // Разукомплектация
    { path: 'disassembly', component: DisassemblyDocumentListComponent },
    { path: 'disassembly/:id', component: DisassemblyDocumentFormComponent },

    { path: '**', redirectTo: '/notfound' }
] as Routes;

