export interface Contact {
  id?: number;
  name: string;
  email: string;
  phone?: string;
  subject?: string;
  message: string;
  typeId?: number;
  priorityId?: number;
  statusId?: number;
  assignedTo?: number;
  response?: string;
  respondedAt?: string;
  createdAt?: string;
}
