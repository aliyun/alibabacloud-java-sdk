// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class PageImageRegistryRequest extends TeaModel {
    /**
     * <p>The page number of the current page in a paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The maximum number of entries to return on each page in a paging query. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The name of the image repository. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>asa</p>
     */
    @NameInMap("RegistryNameLike")
    public String registryNameLike;

    /**
     * <p>The list of image repository types.</p>
     */
    @NameInMap("RegistryTypeInList")
    public java.util.List<String> registryTypeInList;

    /**
     * <p>The list of image repository types to exclude.</p>
     */
    @NameInMap("RegistryTypeNotInList")
    public java.util.List<String> registryTypeNotInList;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source IP address of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>140.207.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static PageImageRegistryRequest build(java.util.Map<String, ?> map) throws Exception {
        PageImageRegistryRequest self = new PageImageRegistryRequest();
        return TeaModel.build(map, self);
    }

    public PageImageRegistryRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public PageImageRegistryRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public PageImageRegistryRequest setRegistryNameLike(String registryNameLike) {
        this.registryNameLike = registryNameLike;
        return this;
    }
    public String getRegistryNameLike() {
        return this.registryNameLike;
    }

    public PageImageRegistryRequest setRegistryTypeInList(java.util.List<String> registryTypeInList) {
        this.registryTypeInList = registryTypeInList;
        return this;
    }
    public java.util.List<String> getRegistryTypeInList() {
        return this.registryTypeInList;
    }

    public PageImageRegistryRequest setRegistryTypeNotInList(java.util.List<String> registryTypeNotInList) {
        this.registryTypeNotInList = registryTypeNotInList;
        return this;
    }
    public java.util.List<String> getRegistryTypeNotInList() {
        return this.registryTypeNotInList;
    }

    public PageImageRegistryRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public PageImageRegistryRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
