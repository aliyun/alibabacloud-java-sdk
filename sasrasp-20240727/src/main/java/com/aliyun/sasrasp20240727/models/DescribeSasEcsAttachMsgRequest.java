// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasEcsAttachMsgRequest extends TeaModel {
    /**
     * <p>The UUID of the ECS asset in Security Center.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("EcsUuID")
    public String ecsUuID;

    /**
     * <p>The language of the response. Valid values:</p>
     * <ul>
     * <li>zh: Chinese.</li>
     * <li>en: English.</li>
     * </ul>
     * <p>If you do not specify this parameter or specify another value, Chinese is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The number of the page to return. Pages start from page 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries to return on each page. Valid values: 1 to 100.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    public static DescribeSasEcsAttachMsgRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasEcsAttachMsgRequest self = new DescribeSasEcsAttachMsgRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSasEcsAttachMsgRequest setEcsUuID(String ecsUuID) {
        this.ecsUuID = ecsUuID;
        return this;
    }
    public String getEcsUuID() {
        return this.ecsUuID;
    }

    public DescribeSasEcsAttachMsgRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeSasEcsAttachMsgRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeSasEcsAttachMsgRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

}
