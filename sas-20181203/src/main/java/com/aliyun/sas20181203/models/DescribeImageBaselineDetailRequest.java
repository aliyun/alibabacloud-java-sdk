// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageBaselineDetailRequest extends TeaModel {
    /**
     * <p>The key of the baseline sub-item.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeImageBaselineItemList~~">DescribeImageBaselineItemList</a> operation to obtain this parameter from the BaselineItemInfos[].BaselineItemKey parameter in the response.
     * This parameter is required. If this parameter is not specified, the API returns HTTP 400 and the error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Values include but are not limited to: ak_leak, duplicate_uid, duplicate_pwd_hash, and non_pwd_user</p>
     */
    @NameInMap("BaselineItemKey")
    public String baselineItemKey;

    /**
     * <p>The UUID of the image.</p>
     * 
     * <strong>example:</strong>
     * <p>06293273b67d19516cfcc712194f****</p>
     */
    @NameInMap("ImageUuid")
    public String imageUuid;

    /**
     * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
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
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeImageBaselineDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageBaselineDetailRequest self = new DescribeImageBaselineDetailRequest();
        return TeaModel.build(map, self);
    }

    public DescribeImageBaselineDetailRequest setBaselineItemKey(String baselineItemKey) {
        this.baselineItemKey = baselineItemKey;
        return this;
    }
    public String getBaselineItemKey() {
        return this.baselineItemKey;
    }

    public DescribeImageBaselineDetailRequest setImageUuid(String imageUuid) {
        this.imageUuid = imageUuid;
        return this;
    }
    public String getImageUuid() {
        return this.imageUuid;
    }

    public DescribeImageBaselineDetailRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeImageBaselineDetailRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
