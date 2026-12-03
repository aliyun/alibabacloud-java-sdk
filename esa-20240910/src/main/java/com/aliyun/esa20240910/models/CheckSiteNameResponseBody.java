// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CheckSiteNameResponseBody extends TeaModel {
    /**
     * <p>The description of the validation result. Valid values:</p>
     * <ul>
     * <li><strong>success</strong>: Success.</li>
     * <li><strong>Site.AlreadyExist</strong>: The user has already added this site.</li>
     * <li><strong>Site.InvalidName</strong>: The site name is invalid.</li>
     * <li><strong>Site.SubSiteUnavailable</strong>: The subsite is unavailable.</li>
     * <li><strong>Site.InternalError</strong>: Other errors.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Indicates whether the site is a subsite. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The site is a subsite.</li>
     * <li><strong>false</strong>: The site is not a subsite.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsSubSite")
    public Boolean isSubSite;

    /**
     * <p>The validation message.</p>
     * 
     * <strong>example:</strong>
     * <p>Site name is available.</p>
     */
    @NameInMap("Messeage")
    public String messeage;

    /**
     * <p>Indicates whether the validation is passed. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Passed.</li>
     * <li><strong>false</strong>: Not passed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Passed")
    public Boolean passed;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CB1A380B-09F0-41BB-280B-72F8FD6DA2FE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CheckSiteNameResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CheckSiteNameResponseBody self = new CheckSiteNameResponseBody();
        return TeaModel.build(map, self);
    }

    public CheckSiteNameResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CheckSiteNameResponseBody setIsSubSite(Boolean isSubSite) {
        this.isSubSite = isSubSite;
        return this;
    }
    public Boolean getIsSubSite() {
        return this.isSubSite;
    }

    public CheckSiteNameResponseBody setMesseage(String messeage) {
        this.messeage = messeage;
        return this;
    }
    public String getMesseage() {
        return this.messeage;
    }

    public CheckSiteNameResponseBody setPassed(Boolean passed) {
        this.passed = passed;
        return this;
    }
    public Boolean getPassed() {
        return this.passed;
    }

    public CheckSiteNameResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
