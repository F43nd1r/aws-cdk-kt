package com.faendir.awscdkkt.generated.services.appmesh

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appmesh.Mesh
import software.amazon.awscdk.services.appmesh.MeshProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.mesh(id: String, initializer: @AwsCdkDsl Mesh.() -> Unit = {}): Mesh = Mesh(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.mesh(
  id: String,
  props: MeshProps,
  initializer: @AwsCdkDsl Mesh.() -> Unit = {},
): Mesh = Mesh(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildMesh(id: String, initializer: @AwsCdkDsl Mesh.Builder.() -> Unit = {}): Mesh = Mesh.Builder.create(this, id).apply(initializer).build()
