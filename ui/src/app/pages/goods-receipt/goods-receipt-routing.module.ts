import {GoodsReceiptItemFormComponent} from "@/pages/goods-receipt/catalog/goods-receipt-item-form.component";
import {GoodsReceiptItemListComponent} from "@/pages/goods-receipt/catalog/goods-receipt-item-list.component";

import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

const routes: Routes = [
    { path: 'goods-receipt/items', component: GoodsReceiptItemListComponent },
    { path: 'goods-receipt/items/:id', component: GoodsReceiptItemFormComponent }
];

@NgModule({
    imports: [RouterModule.forChild(routes)],
    exports: [RouterModule]
})
export class GoodsReceiptRoutingModule {}
