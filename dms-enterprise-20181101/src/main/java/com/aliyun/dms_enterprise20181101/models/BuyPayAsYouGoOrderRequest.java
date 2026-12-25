// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class BuyPayAsYouGoOrderRequest extends TeaModel {
    /**
     * <p>The commodity type. Valid values:</p>
     * <ul>
     * <li><strong>versionType</strong>: control mode</li>
     * <li><strong>SensitiveDataProtection</strong>: sensitive data protection</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SensitiveDataProtection</p>
     */
    @NameInMap("CommodityType")
    public String commodityType;

    /**
     * <p>The usage quota for the control mode or sensitive data protection.</p>
     * <blockquote>
     * <p>One quota can be used for only one database instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("InsNum")
    public Integer insNum;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The type of the control mode. This parameter is required when the commodity type is set to control mode. Valid values:</p>
     * <ul>
     * <li><strong>stand</strong>: stable change</li>
     * <li><strong>safety</strong>: security collaboration</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>stand</p>
     */
    @NameInMap("VersionType")
    public String versionType;

    public static BuyPayAsYouGoOrderRequest build(java.util.Map<String, ?> map) throws Exception {
        BuyPayAsYouGoOrderRequest self = new BuyPayAsYouGoOrderRequest();
        return TeaModel.build(map, self);
    }

    public BuyPayAsYouGoOrderRequest setCommodityType(String commodityType) {
        this.commodityType = commodityType;
        return this;
    }
    public String getCommodityType() {
        return this.commodityType;
    }

    public BuyPayAsYouGoOrderRequest setInsNum(Integer insNum) {
        this.insNum = insNum;
        return this;
    }
    public Integer getInsNum() {
        return this.insNum;
    }

    public BuyPayAsYouGoOrderRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public BuyPayAsYouGoOrderRequest setVersionType(String versionType) {
        this.versionType = versionType;
        return this;
    }
    public String getVersionType() {
        return this.versionType;
    }

}
