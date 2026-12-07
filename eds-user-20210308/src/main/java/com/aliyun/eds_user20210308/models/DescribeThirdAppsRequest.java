// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeThirdAppsRequest extends TeaModel {
    /**
     * <p>The list of identifiers used to filter third-party applications.</p>
     */
    @NameInMap("AppKeys")
    public java.util.List<String> appKeys;

    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The name used to filter third-party applications.</p>
     * 
     * <strong>example:</strong>
     * <p>Report Portal</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The page number to query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of records to return on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static DescribeThirdAppsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeThirdAppsRequest self = new DescribeThirdAppsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeThirdAppsRequest setAppKeys(java.util.List<String> appKeys) {
        this.appKeys = appKeys;
        return this;
    }
    public java.util.List<String> getAppKeys() {
        return this.appKeys;
    }

    public DescribeThirdAppsRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public DescribeThirdAppsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeThirdAppsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeThirdAppsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
