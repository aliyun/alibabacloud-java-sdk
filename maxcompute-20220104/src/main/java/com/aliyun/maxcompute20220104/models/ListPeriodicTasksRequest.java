// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListPeriodicTasksRequest extends TeaModel {
    @NameInMap("marker")
    public String marker;

    @NameInMap("maxItem")
    public Integer maxItem;

    @NameInMap("order")
    public Boolean order;

    @NameInMap("schema")
    public String schema;

    @NameInMap("sortField")
    public String sortField;

    @NameInMap("status")
    public String status;

    @NameInMap("taskNamePrefix")
    public String taskNamePrefix;

    public static ListPeriodicTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPeriodicTasksRequest self = new ListPeriodicTasksRequest();
        return TeaModel.build(map, self);
    }

    public ListPeriodicTasksRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }
    public String getMarker() {
        return this.marker;
    }

    public ListPeriodicTasksRequest setMaxItem(Integer maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Integer getMaxItem() {
        return this.maxItem;
    }

    public ListPeriodicTasksRequest setOrder(Boolean order) {
        this.order = order;
        return this;
    }
    public Boolean getOrder() {
        return this.order;
    }

    public ListPeriodicTasksRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public ListPeriodicTasksRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public ListPeriodicTasksRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListPeriodicTasksRequest setTaskNamePrefix(String taskNamePrefix) {
        this.taskNamePrefix = taskNamePrefix;
        return this;
    }
    public String getTaskNamePrefix() {
        return this.taskNamePrefix;
    }

}
