// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAssetListRequest extends TeaModel {
    /**
     * <p>The page number of the current page. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The advanced filter conditions. The value is a JSON string. Supported keys: <strong>assetType</strong> (the machine_type encoding of the asset type, multiple values separated by commas), <strong>tag</strong> (the tag ID, multiple values separated by commas), <strong>safeStatus</strong> (healthCheck for baseline risks, vul for vulnerabilities, or suspicious for alerts, used to filter risky assets), <strong>region</strong> (the region, multiple values separated by commas), <strong>clientStatus</strong> (online, offline, or pause, multiple values separated by commas), <strong>groupId</strong> (the group ID, multiple values separated by commas), <strong>os</strong> (linux or windows, multiple values separated by commas), <strong>remark</strong> (fuzzy match for public or private IP addresses or instance names), <strong>status</strong> (the running status of the instance, such as Running), and <strong>importentAssetName</strong> (the enumeration constant name for importance: IMPORTANTASSETCODE, GENERALASSETCODE, or TESTASSETCODE).</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;assetType&quot;:&quot;0&quot;,&quot;clientStatus&quot;:&quot;online&quot;}</p>
     */
    @NameInMap("FilterConditions")
    public String filterConditions;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The number of entries to return on each page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static DescribeAssetListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAssetListRequest self = new DescribeAssetListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAssetListRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeAssetListRequest setFilterConditions(String filterConditions) {
        this.filterConditions = filterConditions;
        return this;
    }
    public String getFilterConditions() {
        return this.filterConditions;
    }

    public DescribeAssetListRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeAssetListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeAssetListRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
