// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListUserClawInstanceRequest extends TeaModel {
    /**
     * <p>The instance ID for exact filtering. If you do not specify this parameter, all matched instances are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>b7e2f9a4c1d84e6f9a0b3c5d7e8f1a2b</p>
     */
    @NameInMap("ClawId")
    public String clawId;

    /**
     * <p>The page number. Default value: 1. Note: The server currently only echoes this value and does not actually paginate the list.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>A reserved parameter. The current version of the server does not use this parameter. Specifying this parameter does not take effect.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The number of entries to return on each page. Default value: 20. Note: The server currently only echoes this value and does not actually paginate the list. All matched instances are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically retrieves it.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XXX.XXX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static ListUserClawInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ListUserClawInstanceRequest self = new ListUserClawInstanceRequest();
        return TeaModel.build(map, self);
    }

    public ListUserClawInstanceRequest setClawId(String clawId) {
        this.clawId = clawId;
        return this;
    }
    public String getClawId() {
        return this.clawId;
    }

    public ListUserClawInstanceRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListUserClawInstanceRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListUserClawInstanceRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListUserClawInstanceRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
