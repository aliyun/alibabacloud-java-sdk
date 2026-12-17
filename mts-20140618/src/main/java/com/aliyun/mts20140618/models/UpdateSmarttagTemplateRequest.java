// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class UpdateSmarttagTemplateRequest extends TeaModel {
    /**
     * <p>The analysis types. You can specify multiple types and separate them with commas (,). Valid values:</p>
     * <ul>
     * <li><p><strong>ocr</strong>: recognizes labels from text in images.</p>
     * </li>
     * <li><p><strong>asr</strong>: recognizes labels from audio speech.</p>
     * </li>
     * <li><p><strong>classification</strong>: video categorization.</p>
     * </li>
     * <li><p><strong>shows</strong>: recognizes TV shows in videos.</p>
     * </li>
     * <li><p><strong>face</strong>: recognizes faces in videos.</p>
     * </li>
     * <li><p><strong>role</strong>: recognizes character roles in videos.</p>
     * </li>
     * <li><p><strong>object</strong>: recognizes objects in videos.</p>
     * </li>
     * <li><p><strong>tvstation</strong>: recognizes TV station logos in videos.</p>
     * </li>
     * <li><p><strong>action</strong>: recognizes actions and events in videos.</p>
     * </li>
     * <li><p><strong>emotion</strong>: recognizes facial expressions in videos.</p>
     * </li>
     * <li><p><strong>landmark</strong>: recognizes landmarks in videos.</p>
     * </li>
     * <li><p><strong>scene</strong>: recognizes scenarios in videos.</p>
     * </li>
     * <li><p><strong>movielp</strong>: recognizes movie IPs in videos.</p>
     * </li>
     * <li><p><strong>subtitle</strong>: the caption fetch feature.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ocr,asr</p>
     */
    @NameInMap("AnalyseTypes")
    public String analyseTypes;

    /**
     * <p>The IDs of the face libraries used for recognition. You can specify multiple IDs and separate them with commas (,). You can specify system face library IDs and custom face library IDs. The system face library IDs are as follows:</p>
     * <ul>
     * <li><strong>celebrity</strong>: celebrities.</li>
     * <li><strong>politician</strong>: politicians.</li>
     * <li><strong>sensitive</strong>: sensitive figures.</li>
     * </ul>
     * <p>Default value: <strong>celebrity</strong>, <strong>politician</strong>, and <strong>sensitive</strong>.</p>
     * <blockquote>
     * <p>For more information about custom face library IDs, see <a href="https://help.aliyun.com/document_detail/187777.html">Custom face API description</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>celebrity</p>
     */
    @NameInMap("FaceCategoryIds")
    public String faceCategoryIds;

    /**
     * <p>The parameters for the face algorithm in JSON string format. Currently, the face detection threshold and face recognition threshold are supported.</p>
     * <ul>
     * <li><p><strong>faceDetThreshold</strong>: the face detection threshold. Default value: 0.999. This parameter takes effect only for unknown face analysis.</p>
     * </li>
     * <li><p><strong>faceRegThreshold</strong>: the face recognition threshold. Default value: 0.9.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{ &quot;faceDetThreshold&quot;:0.999, &quot;faceRegThreshold&quot;:0.9 }</p>
     */
    @NameInMap("FaceCustomParamsConfig")
    public String faceCustomParamsConfig;

    /**
     * <p>The industry of the file to be analyzed. Default value: <strong>common</strong> (general industry). Select an appropriate industry so that the system can match the algorithm combination applicable to the industry in the background. Valid values: </p>
     * <ul>
     * <li><strong>microVideo</strong>: short video industry.</li>
     * <li><strong>common</strong>: general industry.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>common</p>
     */
    @NameInMap("Industry")
    public String industry;

    /**
     * <p>Specifies whether the template is the default template. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: yes.</li>
     * <li><strong>false</strong>: no.</li>
     * </ul>
     * <p>Default value: <strong>false</strong>. A user can have only one default template.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsDefault")
    public Boolean isDefault;

    /**
     * <p>The keyword tag configuration. The type parameter specifies the part-of-speech categories. You can specify multiple categories and separate them with commas (,). Valid values:</p>
     * <ul>
     * <li><p>name: person name</p>
     * </li>
     * <li><p>location: location name</p>
     * </li>
     * <li><p>organization: organization name</p>
     * </li>
     * <li><p>other: other</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>If KeywordConfig is not passed, the Keyword field is invalid (not a JSON string), KeywordsConfig does not contain the type field, or the type field is invalid, keywords of all types are returned by default.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{ &quot;type&quot;: &quot;name,location,organization,other&quot; }</p>
     */
    @NameInMap("KeywordConfig")
    public String keywordConfig;

    /**
     * <p>The field scope of the knowledge graph information recognized in the returned tag results in Smart Tag 2.0 and 2.0-custom modes. For more information about the knowledge graph, see <a href="https://help.aliyun.com/document_detail/356383.html">Description of knowledge graph fields in smart tag operations</a>. If this parameter is not specified, is empty, or is invalid (not a JSON string), the following fields are returned by default:</p>
     * <ul>
     * <li><p>movie:</p>
     * <ul>
     * <li><p>name: IP name</p>
     * </li>
     * <li><p>alias: IP alias</p>
     * </li>
     * <li><p>chnl: category</p>
     * </li>
     * <li><p>genre: genre</p>
     * </li>
     * <li><p>country: producing country or region</p>
     * </li>
     * <li><p>language: language</p>
     * </li>
     * <li><p>releaseYear: release year</p>
     * </li>
     * </ul>
     * </li>
     * <li><p>music:</p>
     * <ul>
     * <li>songName: song name</li>
     * <li>artistName: artist name</li>
     * <li>artistArea: artist region, such as Chinese, Japanese, Korean, European and American, or other</li>
     * <li>albumName: album name</li>
     * </ul>
     * </li>
     * <li><p>person:</p>
     * <ul>
     * <li>name: name</li>
     * <li>gender: gender</li>
     * <li>citizenship: nationality</li>
     * <li>occupation: occupation</li>
     * <li>classification: category</li>
     * <li>nationality: ethnicity</li>
     * <li>birthPlace: birthplace</li>
     * <li>birthDate: date of birth</li>
     * </ul>
     * </li>
     * <li><p>landmark:</p>
     * <ul>
     * <li>name: name</li>
     * <li>nameEn: English name</li>
     * <li>description: description</li>
     * <li>address: address</li>
     * </ul>
     * </li>
     * <li><p>item:</p>
     * <ul>
     * <li>brandName: brand</li>
     * <li>finegrainName: fine-grained description</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{ &quot;movie&quot;:&quot;name,alias,chnl,genre&quot;, &quot;music&quot;:&quot;songName,artistName&quot;, &quot;person&quot;:&quot;name,gender&quot; }</p>
     */
    @NameInMap("KnowledgeConfig")
    public String knowledgeConfig;

    /**
     * <p>The tagging type. Default value: <strong>auto</strong>. Valid values:</p>
     * <ul>
     * <li><p><strong>auto</strong>: machine tagging.</p>
     * </li>
     * <li><p><strong>hmi</strong>: human-machine collaboration.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>hmi</p>
     */
    @NameInMap("LabelType")
    public String labelType;

    /**
     * <p>The smart tag version. Default value: 1.0. Valid values:</p>
     * <ul>
     * <li><p>1.0: Smart Tag 1.0.</p>
     * </li>
     * <li><p>2.0: Smart Tag 2.0 (CPV tags).</p>
     * </li>
     * <li><p>2.0-custom: Smart Tag 2.0-custom (custom model for CPV tags).</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1.0</p>
     */
    @NameInMap("LabelVersion")
    public String labelVersion;

    /**
     * <p>The IDs of the landmark libraries used for recognition. You can specify multiple IDs and separate them with commas (,). You can specify system landmark library IDs and custom landmark library IDs. The system landmark library IDs are as follows:</p>
     * <ul>
     * <li><p><strong>common</strong>: general.</p>
     * </li>
     * <li><p>For more information about custom landmark library IDs, see the description of the <a href="https://help.aliyun.com/document_detail/451182.html">Register custom entity photo</a> operation.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>common</p>
     */
    @NameInMap("LandmarkGroupIds")
    public String landmarkGroupIds;

    /**
     * <p>The IDs of the object libraries used for recognition. You can specify multiple IDs and separate them with commas (,). You can specify system object library IDs and custom object library IDs. The system object library IDs are as follows:</p>
     * <ul>
     * <li><p><strong>general</strong>: general.</p>
     * </li>
     * <li><p><strong>item</strong>: commodities.</p>
     * </li>
     * <li><p><strong>weapon</strong>: weapons.</p>
     * </li>
     * <li><p><strong>animal</strong>: animals.</p>
     * </li>
     * <li><p>For more information about custom object library IDs, see the description of the <a href="https://help.aliyun.com/document_detail/451180.html">Register custom entity</a> operation.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>general,item,weapon,animal</p>
     */
    @NameInMap("ObjectGroupIds")
    public String objectGroupIds;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The scenario. Select an appropriate scenario so that the system can match the applicable algorithm combination in the background. Valid values:</p>
     * <ul>
     * <li><p><strong>search</strong>: search scenario.</p>
     * </li>
     * <li><p><strong>recommend</strong>: recommendation scenario.</p>
     * </li>
     * <li><p>Default value: <strong>search</strong>.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>search</p>
     */
    @NameInMap("Scene")
    public String scene;

    /**
     * <p>The smart tag template configuration in JSON character string format. Configuration items include the industry, scenarios, and analysis types. The passed configuration items overwrite the corresponding original configurations in the template.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Industry&quot;:&quot;common&quot;,&quot;Scene&quot;:&quot;search&quot;,&quot;AnalyseTypes&quot;:&quot;ocr,asr,nlp&quot;}</p>
     */
    @NameInMap("TemplateConfig")
    public String templateConfig;

    /**
     * <p>The template ID. You can obtain the ID from the response parameters of the <a href="https://help.aliyun.com/document_detail/187759.html">Add template</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>05de22f255284c7a8d2aab535dde****</p>
     */
    @NameInMap("TemplateId")
    public String templateId;

    /**
     * <p>The custom template name. The name can contain Chinese and English characters and must be up to 120 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>template-example-****</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    public static UpdateSmarttagTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSmarttagTemplateRequest self = new UpdateSmarttagTemplateRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSmarttagTemplateRequest setAnalyseTypes(String analyseTypes) {
        this.analyseTypes = analyseTypes;
        return this;
    }
    public String getAnalyseTypes() {
        return this.analyseTypes;
    }

    public UpdateSmarttagTemplateRequest setFaceCategoryIds(String faceCategoryIds) {
        this.faceCategoryIds = faceCategoryIds;
        return this;
    }
    public String getFaceCategoryIds() {
        return this.faceCategoryIds;
    }

    public UpdateSmarttagTemplateRequest setFaceCustomParamsConfig(String faceCustomParamsConfig) {
        this.faceCustomParamsConfig = faceCustomParamsConfig;
        return this;
    }
    public String getFaceCustomParamsConfig() {
        return this.faceCustomParamsConfig;
    }

    public UpdateSmarttagTemplateRequest setIndustry(String industry) {
        this.industry = industry;
        return this;
    }
    public String getIndustry() {
        return this.industry;
    }

    public UpdateSmarttagTemplateRequest setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }
    public Boolean getIsDefault() {
        return this.isDefault;
    }

    public UpdateSmarttagTemplateRequest setKeywordConfig(String keywordConfig) {
        this.keywordConfig = keywordConfig;
        return this;
    }
    public String getKeywordConfig() {
        return this.keywordConfig;
    }

    public UpdateSmarttagTemplateRequest setKnowledgeConfig(String knowledgeConfig) {
        this.knowledgeConfig = knowledgeConfig;
        return this;
    }
    public String getKnowledgeConfig() {
        return this.knowledgeConfig;
    }

    public UpdateSmarttagTemplateRequest setLabelType(String labelType) {
        this.labelType = labelType;
        return this;
    }
    public String getLabelType() {
        return this.labelType;
    }

    public UpdateSmarttagTemplateRequest setLabelVersion(String labelVersion) {
        this.labelVersion = labelVersion;
        return this;
    }
    public String getLabelVersion() {
        return this.labelVersion;
    }

    public UpdateSmarttagTemplateRequest setLandmarkGroupIds(String landmarkGroupIds) {
        this.landmarkGroupIds = landmarkGroupIds;
        return this;
    }
    public String getLandmarkGroupIds() {
        return this.landmarkGroupIds;
    }

    public UpdateSmarttagTemplateRequest setObjectGroupIds(String objectGroupIds) {
        this.objectGroupIds = objectGroupIds;
        return this;
    }
    public String getObjectGroupIds() {
        return this.objectGroupIds;
    }

    public UpdateSmarttagTemplateRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public UpdateSmarttagTemplateRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public UpdateSmarttagTemplateRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public UpdateSmarttagTemplateRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public UpdateSmarttagTemplateRequest setScene(String scene) {
        this.scene = scene;
        return this;
    }
    public String getScene() {
        return this.scene;
    }

    public UpdateSmarttagTemplateRequest setTemplateConfig(String templateConfig) {
        this.templateConfig = templateConfig;
        return this;
    }
    public String getTemplateConfig() {
        return this.templateConfig;
    }

    public UpdateSmarttagTemplateRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

    public UpdateSmarttagTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

}
