export type TaskData = {
  id: bigint;
  title: string;
  parentFileId: bigint;
  createdById: bigint;
  status: TaskStatus;
  createdAt: string;
  fileType: FileTypes;
};

enum TaskStatus {
  INPROGRESS,
  COMPLETED
}
enum FileTypes {
  FOLDER,
  TASK
}
