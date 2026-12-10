// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAssetsPropertyItemRequest extends TeaModel {
    /**
     * <p>The type of Asset Fingerprints to query. Default value: <strong>sca</strong>. Valid values:</p>
     * <ul>
     * <li><strong>lkm</strong>: kernel module</li>
     * <li><strong>autorun</strong>: startup item</li>
     * <li><strong>web_server</strong>: website</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>lkm</p>
     */
    @NameInMap("Biz")
    public String biz;

    /**
     * <p>The page number of the page to return. Default value: <strong>1</strong>, which indicates the first page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies whether to forcibly refresh the data to be queried. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Forcibly refreshes the data.</li>
     * <li><strong>false</strong>: Does not forcibly refresh the data.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ForceFlush")
    public Boolean forceFlush;

    /**
     * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li>zh: Chinese.</li>
     * <li>en: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The maximum number of entries to return per page during paging in a paged query. The default number of entries per page is 20. If the PageSize parameter is left empty, 20 entries are returned by default.</p>
     * <blockquote>
     * <p>We recommend that you specify a value for PageSize.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The content to query. You must enter different query content based on the value of <strong>SearchItem</strong>:</p>
     * <ul>
     * <li>If <strong>SearchItem</strong> is set to <strong>domain</strong>, enter the domain name of the Asset Fingerprints.</li>
     * <li>If <strong>SearchItem</strong> is set to <strong>module_name</strong>, enter the module name of the Asset Fingerprints.</li>
     * <li>If <strong>SearchItem</strong> is set to <strong>path</strong>, enter the path of the startup item for the Asset Fingerprints.</li>
     * </ul>
     * <blockquote>
     * <p>You must use <strong>SearchItem</strong> and <strong>SearchInfo</strong> together. By specifying both parameters at the same time (Settings for only one parameter is invalid), you can view all data of the Asset Fingerprints with the specified name.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>/lib/systemd/s****</p>
     */
    @NameInMap("SearchInfo")
    public String searchInfo;

    /**
     * <p>The Settings for the conditional search type. You can specify different aggregation search conditions based on the <strong>Biz</strong> parameter. Valid values:</p>
     * <ul>
     * <li>If <strong>Biz</strong> is set to <strong>web_server</strong>, <strong>SearchItem</strong> supports the following search conditions:<ul>
     * <li><strong>domain</strong>: domain name</li>
     * </ul>
     * </li>
     * <li>If <strong>Biz</strong> is set to <strong>lkm</strong>, <strong>SearchItem</strong> supports the following search conditions:<ul>
     * <li><strong>module_name</strong>: module name</li>
     * </ul>
     * </li>
     * <li>If <strong>Biz</strong> is set to <strong>autorun</strong>, <strong>SearchItem</strong> supports the following search conditions:<ul>
     * <li><strong>path</strong>: path of the startup item<blockquote>
     * <p>You must use <strong>SearchItem</strong> and <strong>SearchInfo</strong> together. By specifying both parameters at the same time (Settings for only one parameter is invalid), you can view all data of the Asset Fingerprints with the specified name.</p>
     * </blockquote>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>path</p>
     */
    @NameInMap("SearchItem")
    public String searchItem;

    public static GetAssetsPropertyItemRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAssetsPropertyItemRequest self = new GetAssetsPropertyItemRequest();
        return TeaModel.build(map, self);
    }

    public GetAssetsPropertyItemRequest setBiz(String biz) {
        this.biz = biz;
        return this;
    }
    public String getBiz() {
        return this.biz;
    }

    public GetAssetsPropertyItemRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public GetAssetsPropertyItemRequest setForceFlush(Boolean forceFlush) {
        this.forceFlush = forceFlush;
        return this;
    }
    public Boolean getForceFlush() {
        return this.forceFlush;
    }

    public GetAssetsPropertyItemRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetAssetsPropertyItemRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public GetAssetsPropertyItemRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetAssetsPropertyItemRequest setSearchInfo(String searchInfo) {
        this.searchInfo = searchInfo;
        return this;
    }
    public String getSearchInfo() {
        return this.searchInfo;
    }

    public GetAssetsPropertyItemRequest setSearchItem(String searchItem) {
        this.searchItem = searchItem;
        return this;
    }
    public String getSearchItem() {
        return this.searchItem;
    }

}
