// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSAssetListRequest extends TeaModel {
    /**
     * <p>The asset code. This parameter is required and can be up to 64 characters in length. This code is returned when you create an asset by calling the <a href="~~CreateRCSAsset~~">CreateRCSAsset</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>ASSET_1721932656000a1b2c3</p>
     */
    @NameInMap("AssetCode")
    public String assetCode;

    /**
     * <p>The expiration status filter. If this parameter is not specified, all assets are returned. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: not expired.</li>
     * <li><strong>1</strong>: expired.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ExpireStatus")
    public Long expireStatus;

    /**
     * <p>The current page number, starting from 1. The value must be greater than 0.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public Long pageNo;

    /**
     * <p>The number of entries per page. Valid values: 1 to 50.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The signature name. This parameter is required and can be up to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Chinese_Signature</p>
     */
    @NameInMap("SignName")
    public String signName;

    public static QueryRCSAssetListRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSAssetListRequest self = new QueryRCSAssetListRequest();
        return TeaModel.build(map, self);
    }

    public QueryRCSAssetListRequest setAssetCode(String assetCode) {
        this.assetCode = assetCode;
        return this;
    }
    public String getAssetCode() {
        return this.assetCode;
    }

    public QueryRCSAssetListRequest setExpireStatus(Long expireStatus) {
        this.expireStatus = expireStatus;
        return this;
    }
    public Long getExpireStatus() {
        return this.expireStatus;
    }

    public QueryRCSAssetListRequest setPageNo(Long pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Long getPageNo() {
        return this.pageNo;
    }

    public QueryRCSAssetListRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public QueryRCSAssetListRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

}
