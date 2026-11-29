package com.faendir.awscdkkt.generated.services.deadline

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.deadline.CfnStorageProfile
import software.amazon.awscdk.services.deadline.CfnStorageProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnStorageProfile(
  id: String,
  props: CfnStorageProfileProps,
  initializer: @AwsCdkDsl CfnStorageProfile.() -> Unit = {},
): CfnStorageProfile = CfnStorageProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnStorageProfile(id: String, initializer: @AwsCdkDsl CfnStorageProfile.Builder.() -> Unit = {}): CfnStorageProfile = CfnStorageProfile.Builder.create(this, id).apply(initializer).build()
