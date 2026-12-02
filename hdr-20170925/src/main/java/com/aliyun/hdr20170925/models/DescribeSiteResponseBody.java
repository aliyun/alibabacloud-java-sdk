// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeSiteResponseBody extends TeaModel {
    /**
     * <p>The return code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The site name.</p>
     * 
     * <strong>example:</strong>
     * <p>SH</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The region ID of the site.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>B30A844D-E4CF-5382-A0D4-3DE76A8AD2AE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The site ID.</p>
     * 
     * <strong>example:</strong>
     * <p>si-000bzkmmlwh01trrecuw</p>
     */
    @NameInMap("SiteId")
    public String siteId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The site type.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The user security group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp1466glrmpqfsq4zpjs</p>
     */
    @NameInMap("UserSecurityGroupId")
    public String userSecurityGroupId;

    /**
     * <p>The VPC ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1c3byhnaoj3u96sgk12</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    /**
     * <p>The zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai-l</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static DescribeSiteResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSiteResponseBody self = new DescribeSiteResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSiteResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeSiteResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeSiteResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeSiteResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeSiteResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSiteResponseBody setSiteId(String siteId) {
        this.siteId = siteId;
        return this;
    }
    public String getSiteId() {
        return this.siteId;
    }

    public DescribeSiteResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeSiteResponseBody setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public DescribeSiteResponseBody setUserSecurityGroupId(String userSecurityGroupId) {
        this.userSecurityGroupId = userSecurityGroupId;
        return this;
    }
    public String getUserSecurityGroupId() {
        return this.userSecurityGroupId;
    }

    public DescribeSiteResponseBody setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public DescribeSiteResponseBody setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
