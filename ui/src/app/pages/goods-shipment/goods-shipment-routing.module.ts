import {RouterModule, Routes} from "@angular/router";
import { GoodsShipmentDocumentCatalogComponent } from "@/pages/goods-shipment/catalog/goods-shipment-document-catalog.component";
import { GoodsShipmentDocumentFormComponent } from "@/pages/goods-shipment/form/goods-shipment-document-form.component";
import {NgModule} from "@angular/core";

const routes: Routes = [
    { path: '', component: GoodsShipmentDocumentCatalogComponent },
    { path: 'create', component: GoodsShipmentDocumentFormComponent },
    { path: ':id', component: GoodsShipmentDocumentFormComponent }
];

@NgModule({
    imports: [RouterModule.forChild(routes)],
    exports: [RouterModule]
})
export class GoodsShipmentRoutingModule {}
