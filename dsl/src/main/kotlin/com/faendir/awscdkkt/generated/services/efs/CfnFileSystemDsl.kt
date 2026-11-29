package com.faendir.awscdkkt.generated.services.efs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.efs.CfnFileSystem
import software.amazon.awscdk.services.efs.CfnFileSystemProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFileSystem(id: String, initializer: @AwsCdkDsl CfnFileSystem.() -> Unit = {}): CfnFileSystem = CfnFileSystem(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFileSystem(
  id: String,
  props: CfnFileSystemProps,
  initializer: @AwsCdkDsl CfnFileSystem.() -> Unit = {},
): CfnFileSystem = CfnFileSystem(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFileSystem(id: String, initializer: @AwsCdkDsl CfnFileSystem.Builder.() -> Unit = {}): CfnFileSystem = CfnFileSystem.Builder.create(this, id).apply(initializer).build()
