// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeDnsCacheDomainsRequest extends TeaModel {
    /**
     * <p>The keyword. The search is performed in the &quot;%Keyword%&quot; pattern and is case-insensitive.</p>
     * 
     * <strong>example:</strong>
     * <p>a</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>Specifies the language type for requests and responses. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.
     * Default value: <strong>zh</strong>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The paging Settings for the number of entries per page during a paged query. Maximum value: <strong>100</strong>. Default value: <strong>20</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    public static DescribeDnsCacheDomainsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDnsCacheDomainsRequest self = new DescribeDnsCacheDomainsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDnsCacheDomainsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public DescribeDnsCacheDomainsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeDnsCacheDomainsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDnsCacheDomainsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

}
