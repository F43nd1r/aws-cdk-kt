package com.faendir.awscdkkt.generated.services.s3

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.s3.CfnStorageLensGroup
import software.amazon.awscdk.services.s3.CfnStorageLensGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnStorageLensGroup(
  id: String,
  props: CfnStorageLensGroupProps,
  initializer: @AwsCdkDsl CfnStorageLensGroup.() -> Unit = {},
): CfnStorageLensGroup = CfnStorageLensGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnStorageLensGroup(id: String, initializer: @AwsCdkDsl CfnStorageLensGroup.Builder.() -> Unit = {}): CfnStorageLensGroup = CfnStorageLensGroup.Builder.create(this, id).apply(initializer).build()
