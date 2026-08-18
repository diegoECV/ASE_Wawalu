export interface Enrollment {
  id?: number;
  studentId: number;
  programId: number;
  academicYear: number;
  statusId: number;
  enrollmentDate?: string;
  approvalDate?: string;
  rejectionReason?: string;
  monthlyFee?: number;
  discountPercentage?: number;
  notes?: string;
}
