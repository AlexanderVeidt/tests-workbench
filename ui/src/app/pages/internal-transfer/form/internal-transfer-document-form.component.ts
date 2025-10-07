import { Component, OnInit, Input } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule, FormsModule } from '@angular/forms';
import { InternalTransferDocumentService } from '../../service/internal-transfer-document.service';
import { InternalTransferDocumentDto } from 'src/interfaces/internal-transfer-document.model';
import { InternalTransferItemListComponent } from '../catalog/internal-transfer-item-list.component';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { ButtonModule } from 'primeng/button';
import { InputTextModule } from 'primeng/inputtext';
import { TagModule } from 'primeng/tag';
import { AutoCompleteModule } from 'primeng/autocomplete';

@Component({
    standalone: true,
    selector: 'app-internal-transfer-document-form',
    templateUrl: './internal-transfer-document-form.component.html',
    styleUrls: ['./internal-transfer-document-form.component.css'],
    imports: [
        InternalTransferItemListComponent,
        CommonModule,
        ReactiveFormsModule,
        ButtonModule,
        InputTextModule,
        TagModule,
        RouterModule,
        AutoCompleteModule,
        FormsModule
    ]
})
export class InternalTransferDocumentFormComponent implements OnInit {
    form!: FormGroup;
    id?: number;
    posted = false;
    selectedWarehouse: any;
    filteredWarehouses: any[] = [];

    // Заглушки для складов
    warehouses = [
        { label: 'Склад №1', value: 1 },
        { label: 'Склад №2', value: 2 },
        { label: 'Склад №3', value: 3 }
    ];

    constructor(
        private fb: FormBuilder,
        private service: InternalTransferDocumentService,
        private route: ActivatedRoute,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.id = Number(this.route.snapshot.paramMap.get('id'));
        this.initForm();

        if (this.id) {
            this.service.getById(this.id).subscribe(doc => {
                this.form.patchValue(doc);
                this.posted = doc.posted;
            });
        }
    }

    initForm(): void {
        this.form = this.fb.group({
            documentDate: [new Date(), Validators.required],
            documentNumber: ['', Validators.required],
            sourceWarehouseId: [null, Validators.required],
            targetWarehouseId: [null, Validators.required],
            posted: [false],
            items: [[]]
        });
    }

    save(): void {
        const dto: InternalTransferDocumentDto = this.form.value;
        if (this.id) {
            this.service.update(this.id, dto).subscribe(() => this.router.navigate(['/pages/internal-transfer']));
        } else {
            this.service.create(dto).subscribe(() => this.router.navigate(['/pages/internal-transfer']));
        }
    }

    post(): void {
        if (this.id) {
            this.service.post(this.id).subscribe(() => {
                this.posted = true;
                this.form.get('posted')?.setValue(true);
            });
        }
    }

    unpost(): void {
        if (this.id) {
            this.service.unpost(this.id).subscribe(() => {
                this.posted = false;
                this.form.get('posted')?.setValue(false);
            });
        }
    }

    cancel(): void {
        this.router.navigate(['/pages/internal-transfer']);
    }

    filterWarehouses(event: any): void {
        const query = event.query.toLowerCase();
        this.filteredWarehouses = this.warehouses.filter(w =>
            w.label.toLowerCase().includes(query)
        );
    }


}
