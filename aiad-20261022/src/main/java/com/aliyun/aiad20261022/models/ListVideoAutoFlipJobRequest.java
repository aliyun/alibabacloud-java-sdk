// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListVideoAutoFlipJobRequest extends TeaModel {
    /**
     * <p>The page number. Pages start from 1. Default value: 1. An explicit null value is invalid. The offset, which is calculated by using the formula (PageNumber - 1) × PageSize, cannot exceed 2147483647. Minimum value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Default value: 20. An explicit null value is invalid. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Filters tasks by status. Valid values: CREATED, EXECUTING, FINISHED, and FAILED. The value is case-insensitive, and leading and trailing spaces are ignored. If you do not specify this parameter or leave it empty, all tasks are queried. The value cannot contain control characters and can be up to 32 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>FINISHED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The optional language for displaying error messages, such as zh-CN or en-US. This parameter only affects the displayed text and does not change the error code or task status.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("YikeLang")
    public String yikeLang;

    public static ListVideoAutoFlipJobRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVideoAutoFlipJobRequest self = new ListVideoAutoFlipJobRequest();
        return TeaModel.build(map, self);
    }

    public ListVideoAutoFlipJobRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListVideoAutoFlipJobRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListVideoAutoFlipJobRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListVideoAutoFlipJobRequest setYikeLang(String yikeLang) {
        this.yikeLang = yikeLang;
        return this;
    }
    public String getYikeLang() {
        return this.yikeLang;
    }

}
