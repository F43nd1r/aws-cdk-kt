package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.CfnFieldLevelEncryptionProfile
import software.amazon.awscdk.services.cloudfront.CfnFieldLevelEncryptionProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFieldLevelEncryptionProfile(
  id: String,
  props: CfnFieldLevelEncryptionProfileProps,
  initializer: @AwsCdkDsl CfnFieldLevelEncryptionProfile.() -> Unit = {},
): CfnFieldLevelEncryptionProfile = CfnFieldLevelEncryptionProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFieldLevelEncryptionProfile(id: String, initializer: @AwsCdkDsl CfnFieldLevelEncryptionProfile.Builder.() -> Unit = {}): CfnFieldLevelEncryptionProfile = CfnFieldLevelEncryptionProfile.Builder.create(this, id).apply(initializer).build()
