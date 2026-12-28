// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rocketmq20220801.models;

import com.aliyun.tea.*;

public class ListInstancesShrinkRequest extends TeaModel {
    /**
     * <p>The filter condition for the query. If this parameter is not specified, all instances are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>rmq-cn-7e22ody****</p>
     */
    @NameInMap("filter")
    public String filter;

    /**
     * <p>The page number of the returned results.</p>
     * <p>Valid values: 1 to 100000000.</p>
     * <p>If the specified value is less than 1, the system defaults to 1. If the specified value is greater than 100000000, the system defaults to 100000000.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page.</p>
     * <p>Valid values: 10 to 200.</p>
     * <p>If the specified value is less than 10, the system defaults to 10. If the specified value is greater than 200, the system defaults to 200.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the resource group to which the instance belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmx7caj******</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The primary series code of the instance.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>standard: Standard Edition.</li>
     * <li>ultimate: Platinum Edition.</li>
     * <li>professional: Professional Edition.</li>
     * <li>dedicated: Exclusive Edition.</li>
     * <li>shared: Shared Edition.</li>
     * </ul>
     */
    @NameInMap("seriesCodes")
    public String seriesCodesShrink;

    /**
     * <p>The storage encryption key.</p>
     * 
     * <strong>example:</strong>
     * <p>key-abcdefgh12345678ijkl</p>
     */
    @NameInMap("storageSecretKey")
    public String storageSecretKey;

    /**
     * <p>The list of resource tags used to filter instances.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;key&quot;: &quot;rmq-test&quot;, &quot;value&quot;: &quot;test&quot;}]</p>
     */
    @NameInMap("tags")
    public String tags;

    public static ListInstancesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesShrinkRequest self = new ListInstancesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListInstancesShrinkRequest setFilter(String filter) {
        this.filter = filter;
        return this;
    }
    public String getFilter() {
        return this.filter;
    }

    public ListInstancesShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListInstancesShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListInstancesShrinkRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListInstancesShrinkRequest setSeriesCodesShrink(String seriesCodesShrink) {
        this.seriesCodesShrink = seriesCodesShrink;
        return this;
    }
    public String getSeriesCodesShrink() {
        return this.seriesCodesShrink;
    }

    public ListInstancesShrinkRequest setStorageSecretKey(String storageSecretKey) {
        this.storageSecretKey = storageSecretKey;
        return this;
    }
    public String getStorageSecretKey() {
        return this.storageSecretKey;
    }

    public ListInstancesShrinkRequest setTags(String tags) {
        this.tags = tags;
        return this;
    }
    public String getTags() {
        return this.tags;
    }

}
