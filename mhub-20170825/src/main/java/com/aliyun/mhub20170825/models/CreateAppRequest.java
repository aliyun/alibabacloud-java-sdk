// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mhub20170825.models;

import com.aliyun.tea.*;

public class CreateAppRequest extends TeaModel {
    /**
     * <p>The bundle ID of the iOS application. This parameter is required when you create an iOS application.</p>
     * 
     * <strong>example:</strong>
     * <p>com.test.ios</p>
     */
    @NameInMap("BundleId")
    public String bundleId;

    @NameInMap("ComplianceConfirmed")
    public Boolean complianceConfirmed;

    /**
     * <strong>example:</strong>
     * <p>cn</p>
     */
    @NameInMap("DataRegion")
    public String dataRegion;

    /**
     * <p>The Base64-encoded string of the image.</p>
     * 
     * <strong>example:</strong>
     * <p>Base64-encoded image string</p>
     */
    @NameInMap("EncodedIcon")
    public String encodedIcon;

    /**
     * <p>The ID of the industry to which the application belongs. Valid values:</p>
     * <ul>
     * <li>0: Social</li>
     * <li>1: Photo and video</li>
     * <li>2: Productivity</li>
     * <li>3: Lifestyle</li>
     * <li>4: Food and drink</li>
     * <li>5: Utilities</li>
     * <li>6: Entertainment</li>
     * <li>7: Games</li>
     * <li>8: Kids</li>
     * <li>9: Education</li>
     * <li>10: Newspapers and magazines</li>
     * <li>11: Health and fitness</li>
     * <li>12: Travel</li>
     * <li>13: Music</li>
     * <li>14: Sports</li>
     * <li>15: Business</li>
     * <li>16: News</li>
     * <li>17: Finance</li>
     * <li>18: Reference</li>
     * <li>19: Navigation</li>
     * <li>20: Medical</li>
     * <li>21: Books</li>
     * <li>22: Weather</li>
     * <li>23: Smart IoT</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("IndustryId")
    public String industryId;

    /**
     * <p>The name of the application. The name can be up to 26 characters in length and cannot contain special characters other than underscores.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>My application</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The package name of the Android application. This parameter is required when you create an Android application.</p>
     * 
     * <strong>example:</strong>
     * <p>com.test.android</p>
     */
    @NameInMap("PackageName")
    public String packageName;

    /**
     * <p>The ID of the workspace where the application is created.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("ProductId")
    public String productId;

    /**
     * <p>The type of the application. Valid values:</p>
     * <ul>
     * <li>1: iOS</li>
     * <li>2: Android</li>
     * <li>8: Mobi web</li>
     * <li>9: Mobi mobile</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Type")
    public Integer type;

    public static CreateAppRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAppRequest self = new CreateAppRequest();
        return TeaModel.build(map, self);
    }

    public CreateAppRequest setBundleId(String bundleId) {
        this.bundleId = bundleId;
        return this;
    }
    public String getBundleId() {
        return this.bundleId;
    }

    public CreateAppRequest setComplianceConfirmed(Boolean complianceConfirmed) {
        this.complianceConfirmed = complianceConfirmed;
        return this;
    }
    public Boolean getComplianceConfirmed() {
        return this.complianceConfirmed;
    }

    public CreateAppRequest setDataRegion(String dataRegion) {
        this.dataRegion = dataRegion;
        return this;
    }
    public String getDataRegion() {
        return this.dataRegion;
    }

    public CreateAppRequest setEncodedIcon(String encodedIcon) {
        this.encodedIcon = encodedIcon;
        return this;
    }
    public String getEncodedIcon() {
        return this.encodedIcon;
    }

    public CreateAppRequest setIndustryId(String industryId) {
        this.industryId = industryId;
        return this;
    }
    public String getIndustryId() {
        return this.industryId;
    }

    public CreateAppRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateAppRequest setPackageName(String packageName) {
        this.packageName = packageName;
        return this;
    }
    public String getPackageName() {
        return this.packageName;
    }

    public CreateAppRequest setProductId(String productId) {
        this.productId = productId;
        return this;
    }
    public String getProductId() {
        return this.productId;
    }

    public CreateAppRequest setType(Integer type) {
        this.type = type;
        return this;
    }
    public Integer getType() {
        return this.type;
    }

}
