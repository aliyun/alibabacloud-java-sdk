// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetProgressResponseBody extends TeaModel {
    /**
     * <p>The paging query results.</p>
     */
    @NameInMap("data")
    public GetProgressResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetProgressResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetProgressResponseBody self = new GetProgressResponseBody();
        return TeaModel.build(map, self);
    }

    public GetProgressResponseBody setData(GetProgressResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetProgressResponseBodyData getData() {
        return this.data;
    }

    public GetProgressResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetProgressResponseBodyDataObjectList extends TeaModel {
        /**
         * <p>The number of migrated partitions.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("partitionDone")
        public Long partitionDone;

        /**
         * <p>The number of partitions pending migration.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("partitionTodo")
        public Long partitionTodo;

        /**
         * <p>The amount of migrated data, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1073741824</p>
         */
        @NameInMap("sizeDone")
        public Long sizeDone;

        /**
         * <p>The amount of data pending migration, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>536870912</p>
         */
        @NameInMap("sizeTodo")
        public Long sizeTodo;

        /**
         * <p>The ID of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("sourceId")
        public Long sourceId;

        /**
         * <p>The name of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>source_demo</p>
         */
        @NameInMap("sourceName")
        public String sourceName;

        /**
         * <p>The number of running migration tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("taskDoing")
        public Long taskDoing;

        /**
         * <p>The number of completed migration tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("taskDone")
        public Long taskDone;

        /**
         * <p>The number of pending or failed migration tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("taskTodo")
        public Long taskTodo;

        public static GetProgressResponseBodyDataObjectList build(java.util.Map<String, ?> map) throws Exception {
            GetProgressResponseBodyDataObjectList self = new GetProgressResponseBodyDataObjectList();
            return TeaModel.build(map, self);
        }

        public GetProgressResponseBodyDataObjectList setPartitionDone(Long partitionDone) {
            this.partitionDone = partitionDone;
            return this;
        }
        public Long getPartitionDone() {
            return this.partitionDone;
        }

        public GetProgressResponseBodyDataObjectList setPartitionTodo(Long partitionTodo) {
            this.partitionTodo = partitionTodo;
            return this;
        }
        public Long getPartitionTodo() {
            return this.partitionTodo;
        }

        public GetProgressResponseBodyDataObjectList setSizeDone(Long sizeDone) {
            this.sizeDone = sizeDone;
            return this;
        }
        public Long getSizeDone() {
            return this.sizeDone;
        }

        public GetProgressResponseBodyDataObjectList setSizeTodo(Long sizeTodo) {
            this.sizeTodo = sizeTodo;
            return this;
        }
        public Long getSizeTodo() {
            return this.sizeTodo;
        }

        public GetProgressResponseBodyDataObjectList setSourceId(Long sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public Long getSourceId() {
            return this.sourceId;
        }

        public GetProgressResponseBodyDataObjectList setSourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }
        public String getSourceName() {
            return this.sourceName;
        }

        public GetProgressResponseBodyDataObjectList setTaskDoing(Long taskDoing) {
            this.taskDoing = taskDoing;
            return this;
        }
        public Long getTaskDoing() {
            return this.taskDoing;
        }

        public GetProgressResponseBodyDataObjectList setTaskDone(Long taskDone) {
            this.taskDone = taskDone;
            return this;
        }
        public Long getTaskDone() {
            return this.taskDone;
        }

        public GetProgressResponseBodyDataObjectList setTaskTodo(Long taskTodo) {
            this.taskTodo = taskTodo;
            return this;
        }
        public Long getTaskTodo() {
            return this.taskTodo;
        }

    }

    public static class GetProgressResponseBodyData extends TeaModel {
        /**
         * <p>The list of migration progress for each data source.</p>
         */
        @NameInMap("objectList")
        public java.util.List<GetProgressResponseBodyDataObjectList> objectList;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNum")
        public Integer pageNum;

        /**
         * <p>The number of data sources returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Integer pageSize;

        /**
         * <p>The total number of data sources that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("total")
        public Integer total;

        public static GetProgressResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetProgressResponseBodyData self = new GetProgressResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetProgressResponseBodyData setObjectList(java.util.List<GetProgressResponseBodyDataObjectList> objectList) {
            this.objectList = objectList;
            return this;
        }
        public java.util.List<GetProgressResponseBodyDataObjectList> getObjectList() {
            return this.objectList;
        }

        public GetProgressResponseBodyData setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
            return this;
        }
        public Integer getPageNum() {
            return this.pageNum;
        }

        public GetProgressResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public GetProgressResponseBodyData setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

}
