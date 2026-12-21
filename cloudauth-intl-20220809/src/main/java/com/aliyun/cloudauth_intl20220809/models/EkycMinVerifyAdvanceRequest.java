// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class EkycMinVerifyAdvanceRequest extends TeaModel {
    /**
     * <p>The UNIX timestamp in seconds when the user agreed to share data with the official database. Ensure that a valid timestamp is provided. This parameter is required when Authorize is set to T and DocType is set to IDN01001.</p>
     * 
     * <strong>example:</strong>
     * <p>1797653884</p>
     */
    @NameInMap("AuthorizationTime")
    public String authorizationTime;

    /**
     * <p>Specifies whether to enable verification against authoritative data sources. Valid values:</p>
     * <ul>
     * <li>T: Enable.</li>
     * <li>F: Disable. This is the default value.
     * Description:</li>
     * <li>Applicable ID document types: Chinese resident identity card (CHN01001) and Indonesian ID card (IDN01001). Verification against the Indonesian data source takes effect only when the call node is in the Indonesia region.</li>
     * <li>Data transmission declaration: Enabling this parameter indicates that you agree to transmit the user&quot;s name and ID document number to the authoritative data source in the Chinese mainland or Indonesia for consistency verification.</li>
     * <li>Additional fees: Calls to authoritative data sources incur additional fees. For more information, see Billing overview.</li>
     * <li>Performance impact: After this parameter is enabled, the response time for Chinese mainland ID cards increases by about 1 to 2 seconds, and the response time for Indonesian ID cards increases by about 10 to 30 seconds. Adjust the timeout settings accordingly.</li>
     * <li>Verification result: If the verification fails, SubCode returns 202, 207, 214, 215, 216, 217, or other values. For more information, see the description of Result.SubCode authentication result subcodes.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>T</p>
     */
    @NameInMap("Authorize")
    public String authorize;

    /**
     * <p>[OCR configuration] The type of the ID document. Three input methods are supported:</p>
     * <ol>
     * <li>Specify a country or region: Pass a three-letter country encoding. The system automatically categorizes and recognizes the supported ID document types within this scope. Upon successful recognition, the specific ID document encoding (such as CHN, HKG, or GLB) is returned. For country encodings, see Country code abbreviations.</li>
     * <li>Specify a country or region and an ID document category: Pass a three-letter country encoding followed by a two-digit ID document category number (such as MYS01) for automatic categorization and recognition. For ID document category encodings, see ID document type codes.</li>
     * <li>Specify an exact ID document: Pass an 8-digit exact ID document encoding (a three-letter country encoding followed by a five-digit ID document number, such as CHN01001 for a Chinese mainland ID card or IDN01001 for an Indonesian ID card) to accurately recognize whether the ID document meets expectations. For ID document encodings, see the ID document encoding lookup table.
     * Important: Due to regional model limitations, the ID document types supported for recognition vary by region:</li>
     * </ol>
     * <ul>
     * <li>Singapore and Hong Kong (China) regions: Support the recognition of ID documents listed in the ID document encoding lookup table.</li>
     * <li>Indonesia region: Supports only Indonesian ID cards and global passports (IDN01001 and GLB03002).</li>
     * <li>Malaysia region: Supports only Malaysian ID documents and global passports (MYS01001 to MYS01005, and GLB03002).</li>
     * <li>The Indonesia and Malaysia regions do not support the automatic categorization patterns (Methods 1 and 2).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PHL01001</p>
     */
    @NameInMap("DocType")
    public String docType;

    /**
     * <p>The email address of the user. This parameter is required when Authorize is set to T and DocType is set to IDN01001. The value must be a valid email address.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:user@example.com">user@example.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>[Face verification configuration] Specifies whether to return additional face attributes. Valid values:</p>
     * <ul>
     * <li>Y: Return.</li>
     * <li>N: Do not return. This is the default value.
     * For the output result, see Result.ExtFaceInfo.faceAttributeInfo.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("FaceAttributeCheck")
    public String faceAttributeCheck;

    /**
     * <p>The Base64-encoded face photo. Specify only one of FacePicture, FacePictureUrl, and FacePictureFile.</p>
     * 
     * <strong>example:</strong>
     * <p>base64</p>
     */
    @NameInMap("FacePicture")
    public String facePicture;

    /**
     * <p>The file path of the face photo. You can obtain the file path by using the OpenAPI file upload feature. Specify only one of FacePicture, FacePictureUrl, and FacePictureFile.</p>
     * 
     * <strong>example:</strong>
     * <p>InputStream</p>
     */
    @NameInMap("FacePictureFile")
    public java.io.InputStream facePictureFileObject;

    /**
     * <p>The URL of the face photo. The URL must be an image address that allows public network access. Specify only one of FacePicture, FacePictureUrl, and FacePictureFile.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://digital-face-prod8.oss-cn-hangzhou.aliyuncs.com/1669520556530-expo/default/face/20221127114236530_w3kx2e6t.jpg">https://digital-face-prod8.oss-cn-hangzhou.aliyuncs.com/1669520556530-expo/default/face/20221127114236530_w3kx2e6t.jpg</a></p>
     */
    @NameInMap("FacePictureUrl")
    public String facePictureUrl;

    /**
     * <p>[Face verification configuration] Specifies whether to enable face quality check for the uploaded photo. Valid values:</p>
     * <ul>
     * <li>Y: Enable.</li>
     * <li>N: Disable. This is the default value.
     * If enabled, unqualified face photos are directly blocked, and an UnqualifiedPhoto error is returned without billing. This parameter checks only the face photo. The ID document quality is determined during the ID document check phase.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("FaceQualityCheck")
    public String faceQualityCheck;

    /**
     * <p>The Base64-encoded image of the portrait side of the ID document. Specify only one of IdOcrPicture, IdOcrPictureUrl, and IdOcrPictureFile.</p>
     * 
     * <strong>example:</strong>
     * <p>base64</p>
     */
    @NameInMap("IdOcrPicture")
    public String idOcrPicture;

    /**
     * <p>The file path of the image for the portrait side of the ID document. You can obtain the file path by using the OpenAPI file upload feature. Specify only one of IdOcrPicture, IdOcrPictureUrl, and IdOcrPictureFile.</p>
     * 
     * <strong>example:</strong>
     * <p>InputStream</p>
     */
    @NameInMap("IdOcrPictureFile")
    public java.io.InputStream idOcrPictureFileObject;

    /**
     * <p>The URL of the image for the portrait side of the ID document. The URL must be an image address that allows public network access. Specify only one of IdOcrPicture, IdOcrPictureUrl, and IdOcrPictureFile.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://digital-cardocr-prod8.oss-cn-hangzhou.aliyuncs.com/1669520556530-expo/default/face/20221127114236530_w3kx2e6t.jpg">https://digital-cardocr-prod8.oss-cn-hangzhou.aliyuncs.com/1669520556530-expo/default/face/20221127114236530_w3kx2e6t.jpg</a></p>
     */
    @NameInMap("IdOcrPictureUrl")
    public String idOcrPictureUrl;

    /**
     * <p>[OCR configuration] Specifies whether to enable ID document anti-spoofing check. Valid values:</p>
     * <ul>
     * <li>Y: Enable. This is the default value.</li>
     * <li>N: Disable.
     * For the output result, see Result.ExtIdInfo.ocrIdInfoData.01.spoofInfo. If this parameter is set to N, spoofResult returns N and spoofType is empty.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("IdSpoof")
    public String idSpoof;

    /**
     * <p>[OCR configuration] Specifies whether to enable ID document quality check. Valid values:</p>
     * <ul>
     * <li>1: Enable strict mode.</li>
     * <li>2: Enable loose mode. This is the default value.</li>
     * <li>3: Disable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("IdThreshold")
    public String idThreshold;

    /**
     * <p>The user identifier on the merchant side. The value can be up to 32 characters in length and can contain only letters, digits, underscores (_), and hyphens (-). Desensitize or hash this field in advance.</p>
     * 
     * <strong>example:</strong>
     * <p>user_0001</p>
     */
    @NameInMap("MerchantUserId")
    public String merchantUserId;

    /**
     * <p>The Indonesian mobile phone number. The format is +62 followed by 9 to 11 digits. This parameter is required when Authorize is set to T and DocType is set to IDN01001.</p>
     * 
     * <strong>example:</strong>
     * <p>+6281234567890</p>
     */
    @NameInMap("Mobile")
    public String mobile;

    /**
     * <p>[OCR configuration] Specifies whether to return OCR standardized fields. Valid values:</p>
     * <ul>
     * <li>0: No. This is the default value.</li>
     * <li>1: Yes.
     * For the output result, see Result.ExtIdInfo.ocrStandardData. These fields are returned only when the ID document type supports them.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("OcrValueStandard")
    public String ocrValueStandard;

    public static EkycMinVerifyAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        EkycMinVerifyAdvanceRequest self = new EkycMinVerifyAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public EkycMinVerifyAdvanceRequest setAuthorizationTime(String authorizationTime) {
        this.authorizationTime = authorizationTime;
        return this;
    }
    public String getAuthorizationTime() {
        return this.authorizationTime;
    }

    public EkycMinVerifyAdvanceRequest setAuthorize(String authorize) {
        this.authorize = authorize;
        return this;
    }
    public String getAuthorize() {
        return this.authorize;
    }

    public EkycMinVerifyAdvanceRequest setDocType(String docType) {
        this.docType = docType;
        return this;
    }
    public String getDocType() {
        return this.docType;
    }

    public EkycMinVerifyAdvanceRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public EkycMinVerifyAdvanceRequest setFaceAttributeCheck(String faceAttributeCheck) {
        this.faceAttributeCheck = faceAttributeCheck;
        return this;
    }
    public String getFaceAttributeCheck() {
        return this.faceAttributeCheck;
    }

    public EkycMinVerifyAdvanceRequest setFacePicture(String facePicture) {
        this.facePicture = facePicture;
        return this;
    }
    public String getFacePicture() {
        return this.facePicture;
    }

    public EkycMinVerifyAdvanceRequest setFacePictureFileObject(java.io.InputStream facePictureFileObject) {
        this.facePictureFileObject = facePictureFileObject;
        return this;
    }
    public java.io.InputStream getFacePictureFileObject() {
        return this.facePictureFileObject;
    }

    public EkycMinVerifyAdvanceRequest setFacePictureUrl(String facePictureUrl) {
        this.facePictureUrl = facePictureUrl;
        return this;
    }
    public String getFacePictureUrl() {
        return this.facePictureUrl;
    }

    public EkycMinVerifyAdvanceRequest setFaceQualityCheck(String faceQualityCheck) {
        this.faceQualityCheck = faceQualityCheck;
        return this;
    }
    public String getFaceQualityCheck() {
        return this.faceQualityCheck;
    }

    public EkycMinVerifyAdvanceRequest setIdOcrPicture(String idOcrPicture) {
        this.idOcrPicture = idOcrPicture;
        return this;
    }
    public String getIdOcrPicture() {
        return this.idOcrPicture;
    }

    public EkycMinVerifyAdvanceRequest setIdOcrPictureFileObject(java.io.InputStream idOcrPictureFileObject) {
        this.idOcrPictureFileObject = idOcrPictureFileObject;
        return this;
    }
    public java.io.InputStream getIdOcrPictureFileObject() {
        return this.idOcrPictureFileObject;
    }

    public EkycMinVerifyAdvanceRequest setIdOcrPictureUrl(String idOcrPictureUrl) {
        this.idOcrPictureUrl = idOcrPictureUrl;
        return this;
    }
    public String getIdOcrPictureUrl() {
        return this.idOcrPictureUrl;
    }

    public EkycMinVerifyAdvanceRequest setIdSpoof(String idSpoof) {
        this.idSpoof = idSpoof;
        return this;
    }
    public String getIdSpoof() {
        return this.idSpoof;
    }

    public EkycMinVerifyAdvanceRequest setIdThreshold(String idThreshold) {
        this.idThreshold = idThreshold;
        return this;
    }
    public String getIdThreshold() {
        return this.idThreshold;
    }

    public EkycMinVerifyAdvanceRequest setMerchantUserId(String merchantUserId) {
        this.merchantUserId = merchantUserId;
        return this;
    }
    public String getMerchantUserId() {
        return this.merchantUserId;
    }

    public EkycMinVerifyAdvanceRequest setMobile(String mobile) {
        this.mobile = mobile;
        return this;
    }
    public String getMobile() {
        return this.mobile;
    }

    public EkycMinVerifyAdvanceRequest setOcrValueStandard(String ocrValueStandard) {
        this.ocrValueStandard = ocrValueStandard;
        return this;
    }
    public String getOcrValueStandard() {
        return this.ocrValueStandard;
    }

}
