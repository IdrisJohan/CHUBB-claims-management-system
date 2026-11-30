import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ClaimSubmission } from './claim-submission';

describe('ClaimSubmission', () => {
  let component: ClaimSubmission;
  let fixture: ComponentFixture<ClaimSubmission>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ClaimSubmission],
    }).compileComponents();

    fixture = TestBed.createComponent(ClaimSubmission);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
