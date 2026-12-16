// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListDownstreamTasksRequest extends TeaModel {
    /**
     * <p>The ID of the node whose downstream nodes you want to query. You can obtain the ID from the <code>PagingInfo.Tasks[].Id</code> field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTasks">ListTasks</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The workspace environment where the node resides. A value of <code>Prod</code> indicates the production environment, and a value of <code>Dev</code> indicates the development environment. Default value: <code>Prod</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Prod</p>
     */
    @NameInMap("ProjectEnv")
    public String projectEnv;

    public static ListDownstreamTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDownstreamTasksRequest self = new ListDownstreamTasksRequest();
        return TeaModel.build(map, self);
    }

    public ListDownstreamTasksRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public ListDownstreamTasksRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListDownstreamTasksRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListDownstreamTasksRequest setProjectEnv(String projectEnv) {
        this.projectEnv = projectEnv;
        return this;
    }
    public String getProjectEnv() {
        return this.projectEnv;
    }

}
