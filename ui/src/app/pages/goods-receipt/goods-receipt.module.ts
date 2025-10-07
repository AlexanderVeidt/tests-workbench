import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';
import { TableModule } from 'primeng/table';
import { TagModule } from 'primeng/tag';
import { TextareaModule } from 'primeng/textarea';

import { GoodsReceiptItemFormComponent } from '@/pages/goods-receipt/catalog/goods-receipt-item-form.component';
import { GoodsReceiptDocumentFormComponent } from '@/pages/goods-receipt/form/goods-receipt-document-form.component';
import { GoodsReceiptItemListComponent } from '@/pages/goods-receipt/catalog/goods-receipt-item-list.component';
import { GoodsReceiptDocumentComponent } from '@/pages/goods-receipt/catalog/goods-receipt-document.component';
import { GoodsReceiptRoutingModule } from '@/pages/goods-receipt/goods-receipt-routing.module';

@NgModule({
    declarations: [
        GoodsReceiptItemFormComponent,
        GoodsReceiptDocumentFormComponent,
        GoodsReceiptItemListComponent,
        GoodsReceiptDocumentComponent
    ],
    imports: [
        CommonModule,
        ReactiveFormsModule,
        FormsModule,
        InputTextModule,
        ButtonModule,
        GoodsReceiptRoutingModule,
        TableModule,
        TagModule,
        TextareaModule
    ],
    exports: [
        GoodsReceiptItemFormComponent
    ]
})
export class GoodsReceiptModule {}
