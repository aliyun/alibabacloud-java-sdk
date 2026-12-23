// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mhub20170825.models;

import com.aliyun.tea.*;

public class ModifyAppRequest extends TeaModel {
    /**
     * <p>The AppKey of the application, which uniquely identifies the application in API requests.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("AppKey")
    public String appKey;

    /**
     * <p>The bundle ID of the iOS application.</p>
     * 
     * <strong>example:</strong>
     * <p>com.test.ios</p>
     */
    @NameInMap("BundleId")
    public String bundleId;

    /**
     * <p>The Base64-encoded string of the image.</p>
     * 
     * <strong>example:</strong>
     * <p>Base64-encoded string of the image</p>
     */
    @NameInMap("EncodedIcon")
    public String encodedIcon;

    /**
     * <p>The ID of the industry. Valid values:  </p>
     * <pre><code> * 0: social
     *  * 1: photography and videography
     *  * 2: productivity
     *  * 3: lifestyle
     *  * 4: food and drink
     *  * 5: utilities
     *  * 6: entertainment
     *  * 7: games
     *  * 8: kids
     *  * 9: education
     *  * 10: newspapers and magazines
     *  * 11: health and fitness
     *  * 12: travel
     *  * 13: music
     *  * 14: sports
     *  * 15: business
     *  * 16: news
     *  * 17: finance
     *  * 18: reference
     *  * 19: navigation
     *  * 20: medical
     *  * 21: books
     *  * 22: weather
     *  * 23: smart IoT
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("IndustryId")
    public Integer industryId;

    /**
     * <p>The name of the application.</p>
     * 
     * <strong>example:</strong>
     * <p>My application</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The package name of the Android application.</p>
     * 
     * <strong>example:</strong>
     * <p>com.test.android</p>
     */
    @NameInMap("PackageName")
    public String packageName;

    public static ModifyAppRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyAppRequest self = new ModifyAppRequest();
        return TeaModel.build(map, self);
    }

    public ModifyAppRequest setAppKey(String appKey) {
        this.appKey = appKey;
        return this;
    }
    public String getAppKey() {
        return this.appKey;
    }

    public ModifyAppRequest setBundleId(String bundleId) {
        this.bundleId = bundleId;
        return this;
    }
    public String getBundleId() {
        return this.bundleId;
    }

    public ModifyAppRequest setEncodedIcon(String encodedIcon) {
        this.encodedIcon = encodedIcon;
        return this;
    }
    public String getEncodedIcon() {
        return this.encodedIcon;
    }

    public ModifyAppRequest setIndustryId(Integer industryId) {
        this.industryId = industryId;
        return this;
    }
    public Integer getIndustryId() {
        return this.industryId;
    }

    public ModifyAppRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyAppRequest setPackageName(String packageName) {
        this.packageName = packageName;
        return this;
    }
    public String getPackageName() {
        return this.packageName;
    }

}
