package com.faendir.awscdkkt.generated.services.eks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks.FargateProfile
import software.amazon.awscdk.services.eks.FargateProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.fargateProfile(
  id: String,
  props: FargateProfileProps,
  initializer: @AwsCdkDsl FargateProfile.() -> Unit = {},
): FargateProfile = FargateProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildFargateProfile(id: String, initializer: @AwsCdkDsl FargateProfile.Builder.() -> Unit = {}): FargateProfile = FargateProfile.Builder.create(this, id).apply(initializer).build()
