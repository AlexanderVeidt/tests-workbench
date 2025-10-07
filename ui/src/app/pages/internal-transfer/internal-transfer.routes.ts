import { Routes } from '@angular/router';
import { InternalTransferDocumentComponent } from './internal-transfer-document.component';
import { InternalTransferDocumentFormComponent } from './form/internal-transfer-document-form.component';
import { InternalTransferItemListComponent } from './catalog/internal-transfer-item-list.component';

export const internalTransferRoutes: Routes = [
    { path: '', component: InternalTransferDocumentComponent },
    { path: 'from', component: InternalTransferDocumentFormComponent },
    { path: 'from/:id', component: InternalTransferDocumentFormComponent },
    { path: 'catalog', component: InternalTransferItemListComponent }
];
