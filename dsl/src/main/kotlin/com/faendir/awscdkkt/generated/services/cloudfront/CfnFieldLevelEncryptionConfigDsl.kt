package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.CfnFieldLevelEncryptionConfig
import software.amazon.awscdk.services.cloudfront.CfnFieldLevelEncryptionConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFieldLevelEncryptionConfig(
  id: String,
  props: CfnFieldLevelEncryptionConfigProps,
  initializer: @AwsCdkDsl CfnFieldLevelEncryptionConfig.() -> Unit = {},
): CfnFieldLevelEncryptionConfig = CfnFieldLevelEncryptionConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFieldLevelEncryptionConfig(id: String, initializer: @AwsCdkDsl CfnFieldLevelEncryptionConfig.Builder.() -> Unit = {}): CfnFieldLevelEncryptionConfig = CfnFieldLevelEncryptionConfig.Builder.create(this, id).apply(initializer).build()
