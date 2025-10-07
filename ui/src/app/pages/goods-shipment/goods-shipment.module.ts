import {NgModule} from "@angular/core";
import {GoodsShipmentDocumentCatalogComponent} from "@/pages/goods-shipment/catalog/goods-shipment-document-catalog.component";
import {GoodsShipmentDocumentFormComponent} from "@/pages/goods-shipment/form/goods-shipment-document-form.component";
import {CommonModule} from "@angular/common";
// import {ReactiveFormsModule} from "@angular/forms";
import {GoodsShipmentRoutingModule} from "@/pages/goods-shipment/goods-shipment-routing.module";
import {TableModule} from "primeng/table";
import { ButtonModule } from "primeng/button";
import { ButtonModule } from 'primeng/button';
import {InputNumberModule} from "primeng/inputnumber";
import {CheckboxModule} from "primeng/checkbox";
import {FormsModule} from '@angular/forms';
import { CommonModule } from '@angular/common';

@NgModule({
    declarations: [
        GoodsShipmentDocumentCatalogComponent,
        GoodsShipmentDocumentFormComponent
    ],
    imports: [
        CommonModule,
        // ReactiveFormsModule,
        GoodsShipmentRoutingModule,
        TableModule,
        ButtonModule,
        InputNumberModule,
        CheckboxModule,
        FormsModule,
        CommonModule
    ]
})
export class GoodsShipmentModule {}
