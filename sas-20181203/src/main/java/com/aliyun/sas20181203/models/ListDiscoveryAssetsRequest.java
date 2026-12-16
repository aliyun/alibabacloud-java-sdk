// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListDiscoveryAssetsRequest extends TeaModel {
    /**
     * <p>The asset category. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Subdomain.</li>
     * <li><strong>1</strong>: IP address.</li>
     * <li><strong>2</strong>: Certificate.</li>
     * <li><strong>3</strong>: Domain name details.</li>
     * <li><strong>4</strong>: IP address details.</li>
     * <li><strong>5</strong>: Cloud resource.</li>
     * <li><strong>6</strong>: Cloud asset associated with an IP address.</li>
     * <li><strong>7</strong>: Website. For domain name resources with values from 20 to 24, use the GetDiscoveryAsset operation.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Category")
    public Integer category;

    /**
     * <p>The filter conditions. This parameter is a JSON array string. Each element contains name, value, and logicalExp (AND or OR, default is AND). The supported name values vary based on the Category. In the subdomain scenario, supported names include Scope, Source, Status, SubDomain, RootDomain, RelatedIp, Reg, CreateTime, ExpireTime, Grouped, OrderBy, Order, TagIdList, and IdList. In other scenarios, supported names include RootDomain, SubDomain, RelatedIp, IP, Port, ISP, Status, LicenseStatus, CreateTime, ExpireTime, OrderBy, Order, InstanceId, TagIdList, WebUrl, and WebName. The value for CreateTime and ExpireTime is a binary array of start and end millisecond timestamps.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;SubDomain&quot;,&quot;value&quot;:&quot;<a href="http://www.example.test%22%7D%5D">www.example.test&quot;}]</a></p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The current page number for pagination. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies whether to group assets by root domain name. The server in the current version does not consume this parameter. The actual grouping is controlled by the Grouped condition in Criteria.</p>
     */
    @NameInMap("GroupByRoot")
    public Boolean groupByRoot;

    /**
     * <p>The language type for the request and response messages. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The number of entries to return on each page for pagination. Valid values: 1 to 200. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static ListDiscoveryAssetsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDiscoveryAssetsRequest self = new ListDiscoveryAssetsRequest();
        return TeaModel.build(map, self);
    }

    public ListDiscoveryAssetsRequest setCategory(Integer category) {
        this.category = category;
        return this;
    }
    public Integer getCategory() {
        return this.category;
    }

    public ListDiscoveryAssetsRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public ListDiscoveryAssetsRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListDiscoveryAssetsRequest setGroupByRoot(Boolean groupByRoot) {
        this.groupByRoot = groupByRoot;
        return this;
    }
    public Boolean getGroupByRoot() {
        return this.groupByRoot;
    }

    public ListDiscoveryAssetsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListDiscoveryAssetsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
