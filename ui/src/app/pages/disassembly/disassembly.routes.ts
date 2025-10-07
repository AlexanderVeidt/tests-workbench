import { Routes } from '@angular/router';
import { DisassemblyDocumentListComponent } from 'catalog/disassembly-document-list.component';
import { DisassemblyDocumentFormComponent } from 'from/disassembly-document-form.component';

export const disassemblyRoutes: Routes = [
    { path: '', component: DisassemblyDocumentListComponent },
    { path: ':id', component: DisassemblyDocumentFormComponent }
];
