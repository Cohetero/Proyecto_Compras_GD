import { TestBed } from '@angular/core/testing';

import { ServicioCompra } from './servicio-compra';

describe('ServicioCompra', () => {
  let service: ServicioCompra;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ServicioCompra);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
