import Keycloak from 'keycloak-js';
import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class KeycloakService {
    private keycloak: Keycloak;

    constructor() {
        this.keycloak = new Keycloak({
            url: 'http://localhost:8080',
            realm: 'my-company',
            clientId: 'app-frontend-1'
        });
    }

    init(): Promise<boolean> {
        return this.keycloak.init({ onLoad: 'login-required' });
    }

    getToken(): string {
        return this.keycloak.token || '';
    }

    isAuthenticated(): boolean {
        return !!this.keycloak.token;
    }
}
