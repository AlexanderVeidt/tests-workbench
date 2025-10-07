import { Routes } from '@angular/router';
import { AssemblyDocumentListComponent } from 'catalog/assembly-document-list.component';
import { AssemblyDocumentFormComponent } from 'form/assembly-document-form.component';

export const assemblyRoutes: Routes = [
    { path: '',  component: AssemblyDocumentListComponent },
    { path: ':id', component: AssemblyDocumentFormComponent }
];
