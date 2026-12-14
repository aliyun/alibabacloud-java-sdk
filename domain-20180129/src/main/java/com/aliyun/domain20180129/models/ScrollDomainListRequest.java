// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class ScrollDomainListRequest extends TeaModel {
    /**
     * <p>The ID of the domain name group. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/69362.html">QueryDomainGroupList</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("DomainGroupId")
    public Long domainGroupId;

    /**
     * <p>The domain name status. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: All.</li>
     * <li><strong>1</strong>: Urgent renewal required.</li>
     * <li><strong>2</strong>: Urgent redemption required.</li>
     * <li><strong>3</strong>: Normal.</li>
     * <li><strong>4</strong>: Being transferred out of Alibaba Cloud. </li>
     * <li><strong>5</strong>: Modifying registrant information.</li>
     * <li><strong>6</strong>: Real-name verification not performed.</li>
     * <li><strong>7</strong>: Real-name verification failed. Perform real-name verification again.</li>
     * <li><strong>8</strong>: Under review.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("DomainStatus")
    public Integer domainStatus;

    /**
     * <p>The end time of the expiration date range to query. The value is the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * 
     * <strong>example:</strong>
     * <p>1541520000000</p>
     */
    @NameInMap("EndExpirationDate")
    public Long endExpirationDate;

    /**
     * <p>The maximum length of the domain names to query.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("EndLength")
    public Integer endLength;

    /**
     * <p>The end time of the registration date range to query. The value is the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * 
     * <strong>example:</strong>
     * <p>1541520000000</p>
     */
    @NameInMap("EndRegistrationDate")
    public Long endRegistrationDate;

    /**
     * <p>The excluded keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Excluded")
    public String excluded;

    /**
     * <p>The excluded prefix keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ExcludedPrefix")
    public Boolean excludedPrefix;

    /**
     * <p>The excluded suffix keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ExcludedSuffix")
    public Boolean excludedSuffix;

    /**
     * <p>The domain name composition.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Form")
    public Integer form;

    /**
     * <p>The keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("KeyWord")
    public String keyWord;

    /**
     * <p>The prefix keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("KeyWordPrefix")
    public Boolean keyWordPrefix;

    /**
     * <p>The suffix keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("KeyWordSuffix")
    public Boolean keyWordSuffix;

    /**
     * <p>The language of the error message returned by the API. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * <p>Default value: <strong>en</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The domain name type. Valid values:</p>
     * <ul>
     * <li><strong>New gTLD</strong></li>
     * <li><strong>gTLD</strong></li>
     * <li><strong>ccTLD</strong></li>
     * <li><strong>other</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>gTLD</p>
     */
    @NameInMap("ProductDomainType")
    public String productDomainType;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmw6bpc6n7zai</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The scroll ID used for pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("ScrollId")
    public String scrollId;

    /**
     * <p>The start time of the expiration date range to query. The value is the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * 
     * <strong>example:</strong>
     * <p>1541520000000</p>
     */
    @NameInMap("StartExpirationDate")
    public Long startExpirationDate;

    /**
     * <p>The minimum length of the domain names to query.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("StartLength")
    public Integer startLength;

    /**
     * <p>The start time of the registration date range to query. The value is the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * 
     * <strong>example:</strong>
     * <p>1541520000000</p>
     */
    @NameInMap("StartRegistrationDate")
    public Long startRegistrationDate;

    /**
     * <p>The list of suffixes to query. Separate multiple suffixes with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>com</p>
     */
    @NameInMap("Suffixs")
    public String suffixs;

    /**
     * <p>The publishing status. Valid values:</p>
     * <ul>
     * <li><strong>2</strong>: Published with a Buy It Now price.</li>
     * <li><strong>3</strong>: Published for online negotiation.</li>
     * <li><strong>4</strong>: Published for auction.</li>
     * <li><strong>6</strong>: Published for domain push with a price.</li>
     * <li><strong>-1</strong>: Not published for domain name trading.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>-1</p>
     */
    @NameInMap("TradeType")
    public Integer tradeType;

    /**
     * <p>The IP address of the user. You can set this parameter to <strong>127.0.0.1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("UserClientIp")
    public String userClientIp;

    public static ScrollDomainListRequest build(java.util.Map<String, ?> map) throws Exception {
        ScrollDomainListRequest self = new ScrollDomainListRequest();
        return TeaModel.build(map, self);
    }

    public ScrollDomainListRequest setDomainGroupId(Long domainGroupId) {
        this.domainGroupId = domainGroupId;
        return this;
    }
    public Long getDomainGroupId() {
        return this.domainGroupId;
    }

    public ScrollDomainListRequest setDomainStatus(Integer domainStatus) {
        this.domainStatus = domainStatus;
        return this;
    }
    public Integer getDomainStatus() {
        return this.domainStatus;
    }

    public ScrollDomainListRequest setEndExpirationDate(Long endExpirationDate) {
        this.endExpirationDate = endExpirationDate;
        return this;
    }
    public Long getEndExpirationDate() {
        return this.endExpirationDate;
    }

    public ScrollDomainListRequest setEndLength(Integer endLength) {
        this.endLength = endLength;
        return this;
    }
    public Integer getEndLength() {
        return this.endLength;
    }

    public ScrollDomainListRequest setEndRegistrationDate(Long endRegistrationDate) {
        this.endRegistrationDate = endRegistrationDate;
        return this;
    }
    public Long getEndRegistrationDate() {
        return this.endRegistrationDate;
    }

    public ScrollDomainListRequest setExcluded(String excluded) {
        this.excluded = excluded;
        return this;
    }
    public String getExcluded() {
        return this.excluded;
    }

    public ScrollDomainListRequest setExcludedPrefix(Boolean excludedPrefix) {
        this.excludedPrefix = excludedPrefix;
        return this;
    }
    public Boolean getExcludedPrefix() {
        return this.excludedPrefix;
    }

    public ScrollDomainListRequest setExcludedSuffix(Boolean excludedSuffix) {
        this.excludedSuffix = excludedSuffix;
        return this;
    }
    public Boolean getExcludedSuffix() {
        return this.excludedSuffix;
    }

    public ScrollDomainListRequest setForm(Integer form) {
        this.form = form;
        return this;
    }
    public Integer getForm() {
        return this.form;
    }

    public ScrollDomainListRequest setKeyWord(String keyWord) {
        this.keyWord = keyWord;
        return this;
    }
    public String getKeyWord() {
        return this.keyWord;
    }

    public ScrollDomainListRequest setKeyWordPrefix(Boolean keyWordPrefix) {
        this.keyWordPrefix = keyWordPrefix;
        return this;
    }
    public Boolean getKeyWordPrefix() {
        return this.keyWordPrefix;
    }

    public ScrollDomainListRequest setKeyWordSuffix(Boolean keyWordSuffix) {
        this.keyWordSuffix = keyWordSuffix;
        return this;
    }
    public Boolean getKeyWordSuffix() {
        return this.keyWordSuffix;
    }

    public ScrollDomainListRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ScrollDomainListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ScrollDomainListRequest setProductDomainType(String productDomainType) {
        this.productDomainType = productDomainType;
        return this;
    }
    public String getProductDomainType() {
        return this.productDomainType;
    }

    public ScrollDomainListRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ScrollDomainListRequest setScrollId(String scrollId) {
        this.scrollId = scrollId;
        return this;
    }
    public String getScrollId() {
        return this.scrollId;
    }

    public ScrollDomainListRequest setStartExpirationDate(Long startExpirationDate) {
        this.startExpirationDate = startExpirationDate;
        return this;
    }
    public Long getStartExpirationDate() {
        return this.startExpirationDate;
    }

    public ScrollDomainListRequest setStartLength(Integer startLength) {
        this.startLength = startLength;
        return this;
    }
    public Integer getStartLength() {
        return this.startLength;
    }

    public ScrollDomainListRequest setStartRegistrationDate(Long startRegistrationDate) {
        this.startRegistrationDate = startRegistrationDate;
        return this;
    }
    public Long getStartRegistrationDate() {
        return this.startRegistrationDate;
    }

    public ScrollDomainListRequest setSuffixs(String suffixs) {
        this.suffixs = suffixs;
        return this;
    }
    public String getSuffixs() {
        return this.suffixs;
    }

    public ScrollDomainListRequest setTradeType(Integer tradeType) {
        this.tradeType = tradeType;
        return this;
    }
    public Integer getTradeType() {
        return this.tradeType;
    }

    public ScrollDomainListRequest setUserClientIp(String userClientIp) {
        this.userClientIp = userClientIp;
        return this;
    }
    public String getUserClientIp() {
        return this.userClientIp;
    }

}
